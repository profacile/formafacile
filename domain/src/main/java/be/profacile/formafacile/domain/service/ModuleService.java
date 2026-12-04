package be.profacile.formafacile.domain.service;

import be.profacile.formafacile.domain.model.Formation;
import be.profacile.formafacile.domain.model.Module;
import java.util.List;

/** Contrat métier. Voir docs/services-sprint-3.md et les scénarios UML. */
public interface ModuleService {

    /** UC composition d’une formation / visibilité héritée du parent. */
    List<Module> rechercherPourFormation(Long formationId, String emailAuthentifie);

    /** Activité construire le programme / composition Formation–Module. */
    Module ajouter(Long formationId, Module donnees, String emailAuthentifie);
}
