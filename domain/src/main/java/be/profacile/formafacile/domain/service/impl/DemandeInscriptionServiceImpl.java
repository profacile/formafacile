package be.profacile.formafacile.domain.service.impl;

import static be.profacile.formafacile.domain.service.impl.ReglesMetier.*;

import be.profacile.formafacile.domain.exception.AccesInterditException;
import be.profacile.formafacile.domain.model.DemandeInscription;
import be.profacile.formafacile.domain.model.Formation;
import be.profacile.formafacile.domain.model.NoteInterne;
import be.profacile.formafacile.domain.model.StatutDemande;
import be.profacile.formafacile.domain.model.StatutPublication;
import be.profacile.formafacile.domain.repository.AdministrateurRepository;
import be.profacile.formafacile.domain.repository.DemandeInscriptionRepository;
import be.profacile.formafacile.domain.repository.FormationRepository;
import be.profacile.formafacile.domain.repository.NoteInterneRepository;
import be.profacile.formafacile.domain.service.DemandeInscriptionService;
import java.time.LocalDateTime;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/** Service transactionnel des cas d’utilisation UML. */
@Service
@Transactional(readOnly = true)
public class DemandeInscriptionServiceImpl implements DemandeInscriptionService {
    private final DemandeInscriptionRepository demandes;
    private final FormationRepository formations;
    private final AdministrateurRepository administrateurs;
    private final NoteInterneRepository notes;

    public DemandeInscriptionServiceImpl(
            DemandeInscriptionRepository demandes,
            FormationRepository formations,
            AdministrateurRepository administrateurs,
            NoteInterneRepository notes) {
        this.demandes = demandes;
        this.formations = formations;
        this.administrateurs = administrateurs;
        this.notes = notes;
    }

    // UML : UC formulaire visiteur / état initial NOUVELLE.
    @Override
    @Transactional
    public DemandeInscription creer(Long formationId, DemandeInscription donnees) {
        exiger(donnees != null, "Demande requise");
        Formation formation = reference(formations.findById(idValide(formationId)));
        etat(formation.getStatut() == StatutPublication.PUBLIEE, "Formation non publiée");
        exiger(
                donnees.getConsentementRgpd()
                        && donnees.getNbParticipants() >= 1
                        && donnees.getFormatSouhaite() != null,
                "Consentement, participants et format requis");
        if (donnees.getNbParticipants() > 5) texte(donnees.getEntreprise(), 150);
        DemandeInscription d = new DemandeInscription();
        d.setNom(texte(donnees.getNom(), 80));
        d.setPrenom(texte(donnees.getPrenom(), 80));
        d.setEmail(emailValide(donnees.getEmail()));
        d.setTelephone(facultatif(donnees.getTelephone(), 20));
        d.setEntreprise(facultatif(donnees.getEntreprise(), 150));
        d.setNbParticipants(donnees.getNbParticipants());
        d.setFormatSouhaite(donnees.getFormatSouhaite());
        d.setPeriodeSouhaitee(facultatif(donnees.getPeriodeSouhaitee(), 150));
        d.setMessage(donnees.getMessage());
        d.setConsentementRgpd(true);
        d.setFormation(formation);
        d.setDateDemande(LocalDateTime.now());
        d.setStatut(StatutDemande.NOUVELLE);
        return demandes.saveAndFlush(d);
    }

    // UML : UC suivi administratif / filtre de statut.
    @Override
    public List<DemandeInscription> rechercher(StatutDemande statut, String emailAuthentifie) {
        var admin =
                administrateurs
                        .findByEmail(identite(emailAuthentifie))
                        .orElseThrow(() -> new AccesInterditException("Administrateur requis"));
        return statut == null ? demandes.findAll() : demandes.findByStatut(statut);
    }

    // UML : Diagramme d’états demande / annulation avec trace interne.
    @Override
    @Transactional
    public DemandeInscription changerStatut(
            Long id, StatutDemande cible, String motif, String emailAuthentifie) {
        var admin =
                administrateurs
                        .findByEmail(identite(emailAuthentifie))
                        .orElseThrow(() -> new AccesInterditException("Administrateur requis"));
        DemandeInscription d = reference(demandes.findForModification(idValide(id)));
        exiger(cible != null, "Statut cible requis");
        StatutDemande actuel = d.getStatut();
        etat(actuel != StatutDemande.CLOTUREE && actuel != StatutDemande.ANNULEE, "État terminal");
        if (cible == StatutDemande.ANNULEE) {
            String contenu = texte(motif, Integer.MAX_VALUE);
            d.setStatut(cible);
            demandes.saveAndFlush(d);
            NoteInterne note = new NoteInterne();
            note.setDemande(d);
            note.setAdministrateur(admin);
            note.setDateCreation(LocalDateTime.now());
            note.setContenu(contenu);
            notes.saveAndFlush(note);
            return d;
        }
        var chaine =
                List.of(
                        StatutDemande.NOUVELLE,
                        StatutDemande.CONTACTEE,
                        StatutDemande.EN_ATTENTE_CONFIRMATION,
                        StatutDemande.CONFIRMEE,
                        StatutDemande.CLOTUREE);
        etat(chaine.indexOf(cible) == chaine.indexOf(actuel) + 1, "Transition interdite");
        d.setStatut(cible);
        return demandes.saveAndFlush(d);
    }
}
