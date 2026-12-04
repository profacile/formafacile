package be.profacile.formafacile.domain.service.impl;

import be.profacile.formafacile.domain.model.Module;
import java.util.List;
import be.profacile.formafacile.domain.dto.request.EditionModuleRequest;
import be.profacile.formafacile.domain.service.ModuleService;
import be.profacile.formafacile.domain.repository.ModuleRepository;
import be.profacile.formafacile.domain.repository.FormationRepository;
import be.profacile.formafacile.domain.repository.AdministrateurRepository;
import org.springframework.transaction.annotation.Transactional;

/** Exercice : remplacer les TODO par le comportement des scénarios UML. */
@org.springframework.stereotype.Service
@Transactional(readOnly = true)
public class ModuleServiceImpl implements ModuleService {
    private final ModuleRepository modules;
    private final FormationRepository formations;
    private final AdministrateurRepository administrateurs;

    public ModuleServiceImpl(ModuleRepository modules, FormationRepository formations, AdministrateurRepository administrateurs) {
        this.modules = modules;
        this.formations = formations;
        this.administrateurs = administrateurs;
    }

    // UML : UC composition d’une formation / visibilité héritée du parent.
    @Override
    public List<Module> rechercherPourFormation(Long formationId, String emailAuthentifie) {
        // TODO 1. Relire le scénario nominal, ses alternatives et la garde du diagramme d’états ; écrire les tests succès/refus de ce parcours.
        // TODO 2. Charger la formation ; si non publiée, exiger un compte administrateur.
        // TODO 3. Appeler modules.findByFormationIdOrderByOrdreAsc(formationId) ; ne pas autoriser la lecture d’un brouillon par un id enfant.
        // TODO 4. Retourner les modules au mapper sans remonter le graphe formation/demandes.
        throw new UnsupportedOperationException("ModuleService.rechercherPourFormation à implémenter");
    }

    // UML : Activité construire le programme / composition Formation–Module.
    @Override
    @Transactional
    public Module ajouter(Long formationId, EditionModuleRequest request, String emailAuthentifie) {
        // TODO 1. Relire le scénario nominal, ses alternatives et la garde du diagramme d’états ; écrire les tests succès/refus de ce parcours.
        // TODO 2. Vérifier administrateur et charger formation ; contrôler request non nulle.
        // TODO 3. Valider ordre positif, titre non blanc (150), description requise et durée strictement positive.
        // TODO 4. Vérifier qu’aucun module de cette formation n’a le même ordre ; prévoir la protection concurrente avant une contrainte ajoutée.
        // TODO 5. Relier les deux côtés de l’association et sauvegarder ; ne pas créer de module sans formation.
        throw new UnsupportedOperationException("ModuleService.ajouter à implémenter");
    }
}
