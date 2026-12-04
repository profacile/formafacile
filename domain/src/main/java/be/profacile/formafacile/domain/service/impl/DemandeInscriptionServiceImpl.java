package be.profacile.formafacile.domain.service.impl;

import be.profacile.formafacile.domain.model.NoteInterne;
import be.profacile.formafacile.domain.model.DemandeInscription;
import be.profacile.formafacile.domain.model.StatutDemande;
import java.util.List;
import be.profacile.formafacile.domain.service.DemandeInscriptionService;
import be.profacile.formafacile.domain.repository.DemandeInscriptionRepository;
import be.profacile.formafacile.domain.repository.FormationRepository;
import be.profacile.formafacile.domain.repository.AdministrateurRepository;
import be.profacile.formafacile.domain.repository.NoteInterneRepository;
import org.springframework.transaction.annotation.Transactional;

/** Exercice : remplacer les TODO par le comportement des scénarios UML. */
@org.springframework.stereotype.Service
@Transactional(readOnly = true)
public class DemandeInscriptionServiceImpl implements DemandeInscriptionService {
    private final DemandeInscriptionRepository demandes;
    private final FormationRepository formations;
    private final AdministrateurRepository administrateurs;
    private final NoteInterneRepository notes;

    public DemandeInscriptionServiceImpl(DemandeInscriptionRepository demandes, FormationRepository formations, AdministrateurRepository administrateurs, NoteInterneRepository notes) {
        this.demandes = demandes;
        this.formations = formations;
        this.administrateurs = administrateurs;
        this.notes = notes;
    }

    // Contrat de référence : DemandeInscriptionServiceExerciceTest (-Pexercices-services).
    // UML : UC formulaire visiteur / état initial NOUVELLE.
    @Override
    @Transactional
    public DemandeInscription creer(Long formationId, DemandeInscription donnees) {
        // TODO : donnees vient du mapper REST ; vérifier ses champs métier. Les relations sont chargées via les identifiants séparés, jamais acceptées aveuglément.
        // TODO 1. Relire le scénario nominal, ses alternatives et la garde du diagramme d’états ; écrire les tests succès/refus de ce parcours.
        // TODO 2. Charger une formation PUBLIEE ; refuser les brouillons et dépublications.
        // TODO 3. Valider donnees : noms/email, limites du modèle, nbParticipants >= 1, format renseigné et consentementRgpd égal à TRUE.
        // TODO 4. Au-delà de 5 participants, exiger entreprise et qualifier le parcours entreprise ; aucun paiement ou confirmation automatique.
        // TODO 5. Fixer dateDemande serveur et NOUVELLE ; associer formation et sauvegarder.
        // TODO 6. Retourner un accusé en DTO sans notes internes ni coordonnées des autres demandes.
        throw new UnsupportedOperationException("DemandeInscriptionService.creer à implémenter");
    }

    // Contrat de référence : DemandeInscriptionServiceExerciceTest (-Pexercices-services).
    // UML : UC suivi administratif / filtre de statut.
    @Override
    public List<DemandeInscription> rechercher(StatutDemande statut, String emailAuthentifie) {
        // TODO 1. Relire le scénario nominal, ses alternatives et la garde du diagramme d’états ; écrire les tests succès/refus de ce parcours.
        // TODO 2. Vérifier le compte administrateur avant la lecture.
        // TODO 3. Si statut absent, lister les demandes ; sinon findByStatut ; prévoir pagination REST.
        // TODO 4. Réserver notes et coordonnées au DTO administratif ; aucune liste publique.
        throw new UnsupportedOperationException("DemandeInscriptionService.rechercher à implémenter");
    }

    // Contrat de référence : DemandeInscriptionServiceExerciceTest (-Pexercices-services).
    // UML : Diagramme d’états demande / annulation avec trace interne.
    @Override
    @Transactional
    public DemandeInscription changerStatut(Long id, StatutDemande cible, String motif, String emailAuthentifie) {
        // TODO 1. Relire le scénario nominal, ses alternatives et la garde du diagramme d’états ; écrire les tests succès/refus de ce parcours.
        // TODO 2. Vérifier administrateur puis charger demande ; valider cible non nulle.
        // TODO 3. Autoriser seulement NOUVELLE → CONTACTEE → EN_ATTENTE_CONFIRMATION → CONFIRMEE → CLOTUREE.
        // TODO 4. Autoriser ANNULEE avant clôture, sauf si déjà ANNULEE ; exiger alors un motif non blanc.
        // TODO 5. Refuser les autres transitions et toute mutation d’un état terminal ; protéger les décisions concurrentes.
        // TODO 6. Pour annulation, créer la NoteInterne avec administrateur et date serveur ; sauvegarder note et statut atomiquement.
        throw new UnsupportedOperationException("DemandeInscriptionService.changerStatut à implémenter");
    }
}
