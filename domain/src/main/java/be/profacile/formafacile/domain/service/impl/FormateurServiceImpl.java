package be.profacile.formafacile.domain.service.impl;

import be.profacile.formafacile.domain.model.Formateur;
import java.util.List;
import be.profacile.formafacile.domain.service.FormateurService;
import be.profacile.formafacile.domain.repository.FormateurRepository;
import be.profacile.formafacile.domain.repository.AdministrateurRepository;
import org.springframework.transaction.annotation.Transactional;

/** Exercice : remplacer les TODO par le comportement des scénarios UML. */
@org.springframework.stereotype.Service
@Transactional(readOnly = true)
public class FormateurServiceImpl implements FormateurService {
    private final FormateurRepository formateurs;
    private final AdministrateurRepository administrateurs;

    public FormateurServiceImpl(FormateurRepository formateurs, AdministrateurRepository administrateurs) {
        this.formateurs = formateurs;
        this.administrateurs = administrateurs;
    }

    // Contrat de référence : FormateurServiceExerciceTest (-Pexercices-services).
    // UML : UC consulter les formateurs du catalogue.
    @Override
    public List<Formateur> rechercher() {
        // TODO 1. Relire le scénario nominal, ses alternatives et la garde du diagramme d’états ; écrire les tests succès/refus de ce parcours.
        // TODO 2. Lire le référentiel ; retourner une liste vide si nécessaire.
        // TODO 3. Le mapper public doit limiter les champs au profil utile, sans exposer de coordonnées privées par défaut.
        throw new UnsupportedOperationException("FormateurService.rechercher à implémenter");
    }

    // Contrat de référence : FormateurServiceExerciceTest (-Pexercices-services).
    // UML : UC administrer les formateurs / validation des données.
    @Override
    @Transactional
    public Formateur creer(Formateur donnees, String emailAuthentifie) {
        // TODO : donnees vient du mapper REST ; vérifier ses champs métier. Les relations sont chargées via les identifiants séparés, jamais acceptées aveuglément.
        // TODO 1. Relire le scénario nominal, ses alternatives et la garde du diagramme d’états ; écrire les tests succès/refus de ce parcours.
        // TODO 2. Vérifier le compte administrateur avec emailAuthentifie ; valider donnees non nulle.
        // TODO 3. Valider nom/prénom non blancs (80), email syntaxiquement valide (150) et bio facultative.
        // TODO 4. Créer et sauvegarder le formateur ; ne pas inventer une unicité de l’email absente du contrat JPA.
        // TODO 5. Ne pas créer de compte administrateur ou de mot de passe à partir de ce profil.
        throw new UnsupportedOperationException("FormateurService.creer à implémenter");
    }
}
