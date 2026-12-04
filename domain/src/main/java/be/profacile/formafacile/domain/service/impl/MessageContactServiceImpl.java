package be.profacile.formafacile.domain.service.impl;

import be.profacile.formafacile.domain.model.MessageContact;
import java.util.List;
import be.profacile.formafacile.domain.service.MessageContactService;
import be.profacile.formafacile.domain.repository.MessageContactRepository;
import be.profacile.formafacile.domain.repository.AdministrateurRepository;
import org.springframework.transaction.annotation.Transactional;

/** Exercice : remplacer les TODO par le comportement des scénarios UML. */
@org.springframework.stereotype.Service
@Transactional(readOnly = true)
public class MessageContactServiceImpl implements MessageContactService {
    private final MessageContactRepository messages;
    private final AdministrateurRepository administrateurs;

    public MessageContactServiceImpl(MessageContactRepository messages, AdministrateurRepository administrateurs) {
        this.messages = messages;
        this.administrateurs = administrateurs;
    }

    // Contrat de référence : MessageContactServiceExerciceTest (-Pexercices-services).
    // UML : UC envoyer un contact / état non traité.
    @Override
    @Transactional
    public MessageContact creer(MessageContact donnees) {
        // TODO : donnees vient du mapper REST ; vérifier ses champs métier. Les relations sont chargées via les identifiants séparés, jamais acceptées aveuglément.
        // TODO 1. Relire le scénario nominal, ses alternatives et la garde du diagramme d’états ; écrire les tests succès/refus de ce parcours.
        // TODO 2. Valider donnees, nom (80), email valide (150), sujet (150) et message non blancs.
        // TODO 3. Créer avec dateEnvoi serveur, traite=false et administrateur absent ; ne pas accepter ces champs du visiteur.
        // TODO 4. Sauvegarder ; aucun envoi réel d’email nécessaire pour ce ticket.
        throw new UnsupportedOperationException("MessageContactService.creer à implémenter");
    }

    // Contrat de référence : MessageContactServiceExerciceTest (-Pexercices-services).
    // UML : UC boîte de réception administrative.
    @Override
    public List<MessageContact> rechercherNonTraites(String emailAuthentifie) {
        // TODO 1. Relire le scénario nominal, ses alternatives et la garde du diagramme d’états ; écrire les tests succès/refus de ce parcours.
        // TODO 2. Vérifier administrateur avant de lire les coordonnées et messages.
        // TODO 3. Appeler messages.findByTraiteFalse et mapper en DTO privé ; liste vide si tous traités.
        throw new UnsupportedOperationException("MessageContactService.rechercherNonTraites à implémenter");
    }

    // Contrat de référence : MessageContactServiceExerciceTest (-Pexercices-services).
    // UML : UC marquer traité / attribution au compte connecté.
    @Override
    @Transactional
    public MessageContact traiter(Long id, String emailAuthentifie) {
        // TODO 1. Relire le scénario nominal, ses alternatives et la garde du diagramme d’états ; écrire les tests succès/refus de ce parcours.
        // TODO 2. Résoudre administrateur et charger message ou signaler introuvable.
        // TODO 3. Fixer traite=true et l’administrateur connecté ; ne pas écraser l’auteur d’un traitement existant sans règle validée.
        // TODO 4. Sauvegarder ; répéter l’action doit conserver les données existantes (idempotence).
        throw new UnsupportedOperationException("MessageContactService.traiter à implémenter");
    }
}
