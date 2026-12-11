package be.profacile.formafacile;

import static org.junit.jupiter.api.Assertions.*;

import be.profacile.formafacile.domain.exception.*;
import be.profacile.formafacile.domain.model.*;
import be.profacile.formafacile.domain.repository.*;
import be.profacile.formafacile.domain.service.*;
import be.profacile.formafacile.rest.mapper.*;

import org.junit.jupiter.api.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.*;
import java.util.*;

@SpringBootTest
@Transactional
class ServicesParcoursTest {
    @Autowired AdministrateurRepository admins;
    @Autowired CategorieService categories;
    @Autowired FormateurService formateurs;
    @Autowired FormationService formations;
    @Autowired ModuleService modules;
    @Autowired DemandeInscriptionService demandes;
    @Autowired NoteInterneService notes;
    @Autowired DemandeInscriptionRepository demandeRepo;
    @Autowired FormationMapper formationMapper;
    @Autowired FormationRepository formationRepo;
    String email;
    Long formationId;

    @BeforeEach
    void donnees() {
        email = "admin-" + UUID.randomUUID() + "@example.invalid";
        Administrateur a = new Administrateur();
        a.setEmail(email);
        a.setMotDePasse("fictif-test");
        a.setNom("Admin");
        admins.saveAndFlush(a);
        var categorie = categories.creer("Java-" + UUID.randomUUID(), email);
        Formateur f = new Formateur();
        f.setNom("Exemple");
        f.setPrenom("Test");
        f.setEmail("formateur@example.invalid");
        f.setBio("Bio fictive");
        var formateur = formateurs.creer(f, email);
        Formation d = new Formation();
        d.setTitre("Formation Java");
        d.setSlug("java-" + UUID.randomUUID());
        d.setDescriptionCourte("Initiation");
        d.setDescriptionDetaillee("Programme fictif");
        d.setNiveau(Niveau.DEBUTANT);
        d.setDureeHeures(4);
        d.setFormat(Format.PRESENTIEL);
        d.setPrixIndicatif(BigDecimal.TEN);
        d.setObjectifs("Comprendre");
        d.setPublicCible("Etudiants");
        formationId = formations.creer(d, categorie.getId(), formateur.getId(), email).getId();
    }

    void programme() {
        var m = new be.profacile.formafacile.domain.model.Module();
        m.setOrdre(1);
        m.setTitre("Module 1");
        m.setDescription("Pratique");
        m.setDureeHeures(4);
        modules.ajouter(formationId, m, email);
    }

    @Test
    void parcoursPublicationDemandeEtAnnulationHistorisee() {
        assertTrue(formations.rechercherPubliees().isEmpty());
        programme();
        var publiee = formations.publier(formationId, email);
        assertEquals(StatutPublication.PUBLIEE, formationMapper.toResponse(publiee).statut());
        assertEquals(formationId, formations.consulterPubliee(publiee.getSlug()).getId());
        DemandeInscription d = new DemandeInscription();
        d.setNom("Visiteur");
        d.setPrenom("Fictif");
        d.setEmail("visiteur@example.invalid");
        d.setNbParticipants(1);
        d.setConsentementRgpd(true);
        d.setFormatSouhaite(Format.PRESENTIEL);
        var cree = demandes.creer(formationId, d);
        assertEquals(StatutDemande.NOUVELLE, cree.getStatut());
        assertNotNull(cree.getDateDemande());
        demandes.changerStatut(cree.getId(), StatutDemande.CONTACTEE, null, email);
        demandes.changerStatut(cree.getId(), StatutDemande.ANNULEE, "Annulation fictive", email);
        assertEquals(
                StatutDemande.ANNULEE,
                demandeRepo.findById(cree.getId()).orElseThrow().getStatut());
        assertEquals(
                "Annulation fictive",
                notes.rechercher(cree.getId(), email).getFirst().getContenu());
        formations.depublier(formationId, email);
        assertEquals(1, demandeRepo.count());
        assertTrue(formations.rechercherPubliees().isEmpty());
    }

    @Test
    void publicationSansProgrammeRefusee() {
        assertThrows(ConflitMetierException.class, () -> formations.publier(formationId, email));
    }

    @Test
    void publicNePeutPasLireLeProgrammeBrouillon() {
        assertThrows(
                AccesInterditException.class,
                () -> modules.rechercherPourFormation(formationId, null));
    }

    @Test
    void patchInvalideNeMutilePasLEntiteGeree() {
        Formation patch = new Formation();
        patch.setTitre("Nouveau titre");
        patch.setSlug(" ");
        assertThrows(
                IllegalArgumentException.class,
                () -> formations.modifier(formationId, patch, null, null, null, email));
        assertEquals(
                "Formation Java", formationRepo.findById(formationId).orElseThrow().getTitre());
    }
}
