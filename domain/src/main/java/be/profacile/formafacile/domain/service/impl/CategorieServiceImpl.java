package be.profacile.formafacile.domain.service.impl;

import be.profacile.formafacile.domain.model.Categorie;
import java.util.List;
import be.profacile.formafacile.domain.service.CategorieService;
import be.profacile.formafacile.domain.repository.CategorieRepository;
import be.profacile.formafacile.domain.repository.AdministrateurRepository;
import org.springframework.transaction.annotation.Transactional;

/** Exercice : remplacer les TODO par le comportement des scénarios UML. */
@org.springframework.stereotype.Service
@Transactional(readOnly = true)
public class CategorieServiceImpl implements CategorieService {
    private final CategorieRepository categories;
    private final AdministrateurRepository administrateurs;

    public CategorieServiceImpl(CategorieRepository categories, AdministrateurRepository administrateurs) {
        this.categories = categories;
        this.administrateurs = administrateurs;
    }

    // Contrat de référence : CategorieServiceExerciceTest (-Pexercices-services).
    // UML : UC catalogue / référentiel des catégories.
    @Override
    public List<Categorie> rechercher() {
        // TODO 1. Relire le scénario nominal, ses alternatives et la garde du diagramme d’états ; écrire les tests succès/refus de ce parcours.
        // TODO 2. Lire categories.findAll ; aucune authentification nécessaire pour ce référentiel public.
        // TODO 3. Retourner une liste éventuellement vide ; mapper id et libelle uniquement.
        throw new UnsupportedOperationException("CategorieService.rechercher à implémenter");
    }

    // Contrat de référence : CategorieServiceExerciceTest (-Pexercices-services).
    // UML : UC administrer le catalogue / alternative doublon.
    @Override
    @Transactional
    public Categorie creer(String libelle, String emailAuthentifie) {
        // TODO 1. Relire le scénario nominal, ses alternatives et la garde du diagramme d’états ; écrire les tests succès/refus de ce parcours.
        // TODO 2. Vérifier administrateurs.findByEmail(emailAuthentifie), issu du principal ; refuser tout autre acteur.
        // TODO 3. Valider libelle non blanc et maximum 80 caractères ; vérifier findByLibelleIgnoreCase.
        // TODO 4. Créer puis sauvegarder ; conserver unicité SQL et convertir le doublon concurrent en conflit.
        // TODO 5. Ne pas ajouter de suppression en cascade vers les formations.
        throw new UnsupportedOperationException("CategorieService.creer à implémenter");
    }
}
