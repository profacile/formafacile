package be.profacile.formafacile.domain.service.impl;

import be.profacile.formafacile.domain.model.NoteInterne;
import java.util.List;
import be.profacile.formafacile.domain.service.NoteInterneService;
import be.profacile.formafacile.domain.repository.NoteInterneRepository;
import be.profacile.formafacile.domain.repository.DemandeInscriptionRepository;
import be.profacile.formafacile.domain.repository.AdministrateurRepository;
import org.springframework.transaction.annotation.Transactional;

/** Exercice : remplacer les TODO par le comportement des scénarios UML. */
@org.springframework.stereotype.Service
@Transactional(readOnly = true)
public class NoteInterneServiceImpl implements NoteInterneService {
    private final NoteInterneRepository notes;
    private final DemandeInscriptionRepository demandes;
    private final AdministrateurRepository administrateurs;

    public NoteInterneServiceImpl(NoteInterneRepository notes, DemandeInscriptionRepository demandes, AdministrateurRepository administrateurs) {
        this.notes = notes;
        this.demandes = demandes;
        this.administrateurs = administrateurs;
    }

    // Contrat de référence : NoteInterneServiceExerciceTest (-Pexercices-services).
    // UML : UC suivi demande / note interne privée.
    @Override
    @Transactional
    public NoteInterne ajouter(Long demandeId, String contenu, String emailAuthentifie) {
        // TODO 1. Relire le scénario nominal, ses alternatives et la garde du diagramme d’états ; écrire les tests succès/refus de ce parcours.
        // TODO 2. Résoudre l’administrateur depuis le principal ; charger la demande.
        // TODO 3. Valider contenu non blanc ; auteur et dateCreation sont imposés côté serveur.
        // TODO 4. Créer la note reliée à la demande et à cet administrateur ; sauvegarder sans notifier le visiteur.
        throw new UnsupportedOperationException("NoteInterneService.ajouter à implémenter");
    }

    // Contrat de référence : NoteInterneServiceExerciceTest (-Pexercices-services).
    // UML : Séquence de lecture des notes / alternative accès interdit.
    @Override
    public List<NoteInterne> rechercher(Long demandeId, String emailAuthentifie) {
        // TODO 1. Relire le scénario nominal, ses alternatives et la garde du diagramme d’états ; écrire les tests succès/refus de ce parcours.
        // TODO 2. Vérifier administrateur puis existence de la demande avant toute lecture.
        // TODO 3. Appeler notes.findByDemandeIdOrderByDateCreationAsc ; retourner uniquement au contrôleur administratif.
        // TODO 4. Ne jamais inclure les notes dans l’accusé public d’inscription ou les logs.
        throw new UnsupportedOperationException("NoteInterneService.rechercher à implémenter");
    }
}
