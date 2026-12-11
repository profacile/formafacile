package be.profacile.formafacile.domain.service;

import static be.profacile.formafacile.domain.support.ExerciceFixtures.*;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import be.profacile.formafacile.domain.exception.*;
import be.profacile.formafacile.domain.model.*;
import be.profacile.formafacile.domain.repository.*;
import be.profacile.formafacile.domain.service.impl.*;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import java.time.*;
import java.util.*;

/** Contrat de régression métier, exécuté dans le build standard. */
@Tag("exercice-services")
class FormationServiceExerciceTest {
    private final FormationRepository formations = mock(FormationRepository.class);
    private final CategorieRepository categories = mock(CategorieRepository.class);
    private final FormateurRepository formateurs = mock(FormateurRepository.class);
    private final ModuleRepository modules = mock(ModuleRepository.class);
    private final AdministrateurRepository administrateurs = mock(AdministrateurRepository.class);
    private final FormationService service =
            new FormationServiceImpl(formations, categories, formateurs, modules, administrateurs);

    @Test
    void cataloguePublicExclutBrouillons() {
        var f = formation();
        f.setStatut(StatutPublication.PUBLIEE);
        when(formations.findByStatut(StatutPublication.PUBLIEE)).thenReturn(List.of(f));
        assertEquals(List.of(f), service.rechercherPubliees());
    }

    @Test
    void publicationSansModuleRefusee() {
        when(administrateurs.findByEmail(EMAIL)).thenReturn(Optional.of(admin()));
        var f = formation();
        when(formations.findById(1L)).thenReturn(Optional.of(f));
        org.mockito.Mockito.lenient()
                .when(formations.findForModification(1L))
                .thenReturn(Optional.of(f));
        assertThrows(ConflitMetierException.class, () -> service.publier(1L, EMAIL));
        assertEquals(StatutPublication.BROUILLON, f.getStatut());
        sansEcriture(formations);
    }

    @Test
    void programmeCompletPeutEtrePublie() {
        when(administrateurs.findByEmail(EMAIL)).thenReturn(Optional.of(admin()));
        var f = formation();
        var m = new be.profacile.formafacile.domain.model.Module();
        m.setTitre("Module");
        m.setDescription("Contenu");
        m.setOrdre(1);
        m.setDureeHeures(2);
        m.setFormation(f);
        f.getModules().add(m);
        when(formations.findById(1L)).thenReturn(Optional.of(f));
        org.mockito.Mockito.lenient()
                .when(formations.findForModification(1L))
                .thenReturn(Optional.of(f));
        when(modules.findByFormationIdOrderByOrdreAsc(1L)).thenReturn(List.of(m));
        echo(formations);
        assertEquals(StatutPublication.PUBLIEE, service.publier(1L, EMAIL).getStatut());
        avecEcriture(formations);
    }

    @Test
    void depublicationConserveLeProgramme() {
        when(administrateurs.findByEmail(EMAIL)).thenReturn(Optional.of(admin()));
        var f = formation();
        f.setStatut(StatutPublication.PUBLIEE);
        var m = new be.profacile.formafacile.domain.model.Module();
        f.getModules().add(m);
        when(formations.findById(1L)).thenReturn(Optional.of(f));
        org.mockito.Mockito.lenient()
                .when(formations.findForModification(1L))
                .thenReturn(Optional.of(f));
        echo(formations);
        var r = service.depublier(1L, EMAIL);
        assertEquals(StatutPublication.DEPUBLIEE, r.getStatut());
        assertEquals(1, r.getModules().size());
    }

    @Test
    void detailAbsentSignaleIntrouvable() {
        assertThrows(RessourceIntrouvableException.class, () -> service.consulterPubliee("absent"));
    }

    @Test
    void creationResteBrouillonMalgreEtatDesDonnees() {
        when(administrateurs.findByEmail(EMAIL)).thenReturn(Optional.of(admin()));
        var c = new Categorie();
        var f = new Formateur();
        when(categories.findById(2L)).thenReturn(Optional.of(c));
        when(formateurs.findById(3L)).thenReturn(Optional.of(f));
        echo(formations);
        var d = formation();
        d.setStatut(StatutPublication.PUBLIEE);
        var r = service.creer(d, 2L, 3L, EMAIL);
        assertEquals(StatutPublication.BROUILLON, r.getStatut());
        assertSame(c, r.getCategorie());
        assertSame(f, r.getFormateur());
        avecEcriture(formations);
    }

    @Test
    void patchSansDureeConserveLaDureeExistante() {
        when(administrateurs.findByEmail(EMAIL)).thenReturn(Optional.of(admin()));
        var f = formation();
        when(formations.findById(1L)).thenReturn(Optional.of(f));
        org.mockito.Mockito.lenient()
                .when(formations.findForModification(1L))
                .thenReturn(Optional.of(f));
        echo(formations);
        var d = new Formation();
        d.setTitre("Nouveau titre");
        var r = service.modifier(1L, d, null, null, null, EMAIL);
        assertEquals(2, r.getDureeHeures());
        assertEquals("java", r.getSlug());
        assertEquals("Nouveau titre", r.getTitre());
    }
}
