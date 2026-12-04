package be.profacile.formafacile.domain.service;

import be.profacile.formafacile.domain.model.Categorie;
import java.util.List;

/** Contrat métier. Voir docs/services-sprint-3.md et les scénarios UML. */
public interface CategorieService {

    /** UC catalogue / référentiel des catégories. */
    List<Categorie> rechercher();

    /** UC administrer le catalogue / alternative doublon. */
    Categorie creer(String libelle, String emailAuthentifie);
}
