package be.profacile.formafacile.domain.service.impl;

import be.profacile.formafacile.domain.model.Administrateur;
import be.profacile.formafacile.domain.service.AdministrateurService;
import be.profacile.formafacile.domain.repository.AdministrateurRepository;
import org.springframework.transaction.annotation.Transactional;

/** Exercice : remplacer les TODO par le comportement des scénarios UML. */
@org.springframework.stereotype.Service
@Transactional(readOnly = true)
public class AdministrateurServiceImpl implements AdministrateurService {
    private final AdministrateurRepository administrateurs;

    public AdministrateurServiceImpl(AdministrateurRepository administrateurs) {
        this.administrateurs = administrateurs;
    }

    // Contrat de référence : AdministrateurServiceExerciceTest (-Pexercices-services).
    // UML : Acteur administrateur / contrôle d’accès commun.
    @Override
    public Administrateur consulterCompteConnecte(String emailAuthentifie) {
        // TODO 1. Relire le scénario nominal, ses alternatives et la garde du diagramme d’états ; écrire les tests succès/refus de ce parcours.
        // TODO 2. Charger administrateurs.findByEmail(emailAuthentifie) provenant du principal vérifié.
        // TODO 3. Refuser compte absent ; ne pas accepter un rôle ADMIN choisi par le client.
        // TODO 4. Retourner au mapper interne, sans hash dans les réponses et journaux ; le JWT reste une tâche du socle.
        throw new UnsupportedOperationException("AdministrateurService.consulterCompteConnecte à implémenter");
    }
}
