package be.profacile.formafacile.domain.service;

import be.profacile.formafacile.domain.model.Administrateur;

/** Contrat métier. Voir docs/services-sprint-3.md et les scénarios UML. */
public interface AdministrateurService {

    /** Acteur administrateur / contrôle d’accès commun. */
    Administrateur consulterCompteConnecte(String emailAuthentifie);
}
