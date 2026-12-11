package be.profacile.formafacile.domain.service.impl;

import static be.profacile.formafacile.domain.service.impl.ReglesMetier.*;

import be.profacile.formafacile.domain.exception.*;
import be.profacile.formafacile.domain.model.*;
import be.profacile.formafacile.domain.model.Formation;
import be.profacile.formafacile.domain.model.Module;
import be.profacile.formafacile.domain.repository.AdministrateurRepository;
import be.profacile.formafacile.domain.repository.FormationRepository;
import be.profacile.formafacile.domain.repository.ModuleRepository;
import be.profacile.formafacile.domain.service.ModuleService;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.*;
import java.util.*;
import java.util.List;

/** Service transactionnel des cas d’utilisation UML. */
@Service
@Transactional(readOnly = true)
public class ModuleServiceImpl implements ModuleService {
    private final ModuleRepository modules;
    private final FormationRepository formations;
    private final AdministrateurRepository administrateurs;

    public ModuleServiceImpl(
            ModuleRepository modules,
            FormationRepository formations,
            AdministrateurRepository administrateurs) {
        this.modules = modules;
        this.formations = formations;
        this.administrateurs = administrateurs;
    }

    // UML : UC composition d’une formation / visibilité héritée du parent.
    @Override
    public List<Module> rechercherPourFormation(Long formationId, String emailAuthentifie) {
        Formation formation = reference(formations.findById(idValide(formationId)));
        if (formation.getStatut() != StatutPublication.PUBLIEE) {
            administrateurs
                    .findByEmail(identite(emailAuthentifie))
                    .orElseThrow(() -> new AccesInterditException("Administrateur requis"));
        }
        return modules.findByFormationIdOrderByOrdreAsc(formationId);
    }

    // UML : Activité construire le programme / composition Formation–Module.
    @Override
    @Transactional
    public Module ajouter(Long formationId, Module donnees, String emailAuthentifie) {
        var admin =
                administrateurs
                        .findByEmail(identite(emailAuthentifie))
                        .orElseThrow(() -> new AccesInterditException("Administrateur requis"));
        exiger(donnees != null, "Module requis");
        Formation formation = reference(formations.findForModification(idValide(formationId)));
        String titre = texte(donnees.getTitre(), 150);
        String description = texte(donnees.getDescription(), Integer.MAX_VALUE);
        exiger(
                donnees.getOrdre() > 0 && donnees.getDureeHeures() > 0,
                "Ordre et durée positifs requis");
        etat(
                !modules.existsByFormationIdAndOrdre(formationId, donnees.getOrdre()),
                "Ordre déjà utilisé");
        Module module = new Module();
        module.setFormation(formation);
        module.setTitre(titre);
        module.setDescription(description);
        module.setOrdre(donnees.getOrdre());
        module.setDureeHeures(donnees.getDureeHeures());
        formation.getModules().add(module);
        return modules.saveAndFlush(module);
    }
}
