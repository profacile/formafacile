package be.profacile.formafacile.domain.service.impl;

import static be.profacile.formafacile.domain.service.impl.ReglesMetier.*;

import be.profacile.formafacile.domain.exception.AccesInterditException;
import be.profacile.formafacile.domain.model.Categorie;
import be.profacile.formafacile.domain.model.Formateur;
import be.profacile.formafacile.domain.model.Formation;
import be.profacile.formafacile.domain.model.Module;
import be.profacile.formafacile.domain.model.StatutPublication;
import be.profacile.formafacile.domain.repository.AdministrateurRepository;
import be.profacile.formafacile.domain.repository.CategorieRepository;
import be.profacile.formafacile.domain.repository.FormateurRepository;
import be.profacile.formafacile.domain.repository.FormationRepository;
import be.profacile.formafacile.domain.repository.ModuleRepository;
import be.profacile.formafacile.domain.service.FormationService;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/** Service transactionnel des cas d’utilisation UML. */
@Service
@Transactional(readOnly = true)
public class FormationServiceImpl implements FormationService {
    private final FormationRepository formations;
    private final CategorieRepository categories;
    private final FormateurRepository formateurs;
    private final ModuleRepository modules;
    private final AdministrateurRepository administrateurs;

    public FormationServiceImpl(
            FormationRepository formations,
            CategorieRepository categories,
            FormateurRepository formateurs,
            ModuleRepository modules,
            AdministrateurRepository administrateurs) {
        this.formations = formations;
        this.categories = categories;
        this.formateurs = formateurs;
        this.modules = modules;
        this.administrateurs = administrateurs;
    }

    // UML : UC catalogue public / état PUBLIEE.
    @Override
    public List<Formation> rechercherPubliees() {
        return formations.findByStatut(StatutPublication.PUBLIEE);
    }

    // UML : UC détail formation / identifiant public slug.
    @Override
    public Formation consulterPubliee(String slug) {
        return reference(
                formations.findBySlugAndStatut(texte(slug, 120), StatutPublication.PUBLIEE));
    }

    // UML : UC rédiger une formation / état initial BROUILLON.
    @Override
    @Transactional
    public Formation creer(
            Formation donnees, Long categorieId, Long formateurId, String emailAuthentifie) {
        var admin =
                administrateurs
                        .findByEmail(identite(emailAuthentifie))
                        .orElseThrow(() -> new AccesInterditException("Administrateur requis"));
        exiger(donnees != null, "Formation requise");
        Formation f = new Formation();
        f.setTitre(texte(donnees.getTitre(), 150));
        f.setSlug(texte(donnees.getSlug(), 120));
        f.setDescriptionCourte(texte(donnees.getDescriptionCourte(), 300));
        f.setDescriptionDetaillee(texte(donnees.getDescriptionDetaillee(), Integer.MAX_VALUE));
        f.setNiveau(donnees.getNiveau());
        f.setFormat(donnees.getFormat());
        exiger(
                f.getNiveau() != null && f.getFormat() != null && donnees.getDureeHeures() > 0,
                "Niveau, format et durée requis");
        f.setDureeHeures(donnees.getDureeHeures());
        prix(donnees.getPrixIndicatif());
        f.setPrixIndicatif(donnees.getPrixIndicatif());
        f.setPrerequis(donnees.getPrerequis());
        f.setObjectifs(texte(donnees.getObjectifs(), Integer.MAX_VALUE));
        f.setPublicCible(texte(donnees.getPublicCible(), 255));
        etat(!formations.existsBySlug(f.getSlug()), "Slug déjà utilisé");
        f.setCategorie(reference(categories.findById(idValide(categorieId))));
        f.setFormateur(reference(formateurs.findById(idValide(formateurId))));
        f.setStatut(StatutPublication.BROUILLON);
        return formations.saveAndFlush(f);
    }

    // UML : Activité modifier une formation / PATCH contrôlé.
    @Override
    @Transactional
    // PATCH : dureeHeures null reste inchangé ; les relations null restent inchangées.
    public Formation modifier(
            Long id,
            Formation donnees,
            Integer dureeHeures,
            Long categorieId,
            Long formateurId,
            String emailAuthentifie) {
        var admin =
                administrateurs
                        .findByEmail(identite(emailAuthentifie))
                        .orElseThrow(() -> new AccesInterditException("Administrateur requis"));
        exiger(donnees != null, "Modifications requises");
        Formation existante = reference(formations.findForModification(idValide(id)));
        Formation fusion = new Formation();
        fusion.setTitre(donnees.getTitre() == null ? existante.getTitre() : donnees.getTitre());
        fusion.setSlug(donnees.getSlug() == null ? existante.getSlug() : donnees.getSlug());
        fusion.setDescriptionCourte(
                donnees.getDescriptionCourte() == null
                        ? existante.getDescriptionCourte()
                        : donnees.getDescriptionCourte());
        fusion.setDescriptionDetaillee(
                donnees.getDescriptionDetaillee() == null
                        ? existante.getDescriptionDetaillee()
                        : donnees.getDescriptionDetaillee());
        fusion.setNiveau(donnees.getNiveau() == null ? existante.getNiveau() : donnees.getNiveau());
        fusion.setFormat(donnees.getFormat() == null ? existante.getFormat() : donnees.getFormat());
        fusion.setDureeHeures(dureeHeures == null ? existante.getDureeHeures() : dureeHeures);
        fusion.setPrixIndicatif(
                donnees.getPrixIndicatif() == null
                        ? existante.getPrixIndicatif()
                        : donnees.getPrixIndicatif());
        fusion.setPrerequis(
                donnees.getPrerequis() == null ? existante.getPrerequis() : donnees.getPrerequis());
        fusion.setObjectifs(
                donnees.getObjectifs() == null ? existante.getObjectifs() : donnees.getObjectifs());
        fusion.setPublicCible(
                donnees.getPublicCible() == null
                        ? existante.getPublicCible()
                        : donnees.getPublicCible());
        donnees = fusion;
        Formation f = new Formation();
        f.setTitre(texte(donnees.getTitre(), 150));
        f.setSlug(texte(donnees.getSlug(), 120));
        f.setDescriptionCourte(texte(donnees.getDescriptionCourte(), 300));
        f.setDescriptionDetaillee(texte(donnees.getDescriptionDetaillee(), Integer.MAX_VALUE));
        f.setNiveau(donnees.getNiveau());
        f.setFormat(donnees.getFormat());
        exiger(
                f.getNiveau() != null && f.getFormat() != null && donnees.getDureeHeures() > 0,
                "Niveau, format et durée requis");
        f.setDureeHeures(donnees.getDureeHeures());
        prix(donnees.getPrixIndicatif());
        f.setPrixIndicatif(donnees.getPrixIndicatif());
        f.setPrerequis(donnees.getPrerequis());
        f.setObjectifs(texte(donnees.getObjectifs(), Integer.MAX_VALUE));
        f.setPublicCible(texte(donnees.getPublicCible(), 255));
        etat(!formations.existsBySlugAndIdNot(f.getSlug(), id), "Slug déjà utilisé");
        Categorie categorie =
                categorieId == null
                        ? existante.getCategorie()
                        : reference(categories.findById(idValide(categorieId)));
        Formateur formateur =
                formateurId == null
                        ? existante.getFormateur()
                        : reference(formateurs.findById(idValide(formateurId)));
        if (existante.getStatut() == StatutPublication.PUBLIEE) verifierProgramme(existante);
        existante.setTitre(f.getTitre());
        existante.setSlug(f.getSlug());
        existante.setDescriptionCourte(f.getDescriptionCourte());
        existante.setDescriptionDetaillee(f.getDescriptionDetaillee());
        existante.setNiveau(f.getNiveau());
        existante.setFormat(f.getFormat());
        existante.setDureeHeures(f.getDureeHeures());
        existante.setPrixIndicatif(f.getPrixIndicatif());
        existante.setPrerequis(f.getPrerequis());
        existante.setObjectifs(f.getObjectifs());
        existante.setPublicCible(f.getPublicCible());
        existante.setCategorie(categorie);
        existante.setFormateur(formateur);
        return formations.saveAndFlush(existante);
    }

    // UML : Diagramme d’états BROUILLON/DEPUBLIEE → PUBLIEE.
    @Override
    @Transactional
    public Formation publier(Long id, String emailAuthentifie) {
        var admin =
                administrateurs
                        .findByEmail(identite(emailAuthentifie))
                        .orElseThrow(() -> new AccesInterditException("Administrateur requis"));
        Formation f = reference(formations.findForModification(idValide(id)));
        etat(
                f.getStatut() == StatutPublication.BROUILLON
                        || f.getStatut() == StatutPublication.DEPUBLIEE,
                "État non publiable");
        verifierProgramme(f);
        texte(f.getTitre(), 150);
        texte(f.getSlug(), 120);
        texte(f.getDescriptionCourte(), 300);
        texte(f.getDescriptionDetaillee(), Integer.MAX_VALUE);
        texte(f.getObjectifs(), Integer.MAX_VALUE);
        texte(f.getPublicCible(), 255);
        prix(f.getPrixIndicatif());
        exiger(
                f.getCategorie() != null
                        && f.getFormateur() != null
                        && f.getNiveau() != null
                        && f.getFormat() != null
                        && f.getDureeHeures() > 0,
                "Formation incomplète");
        f.setStatut(StatutPublication.PUBLIEE);
        return formations.saveAndFlush(f);
    }

    // UML : Diagramme d’états PUBLIEE → DEPUBLIEE.
    @Override
    @Transactional
    public Formation depublier(Long id, String emailAuthentifie) {
        var admin =
                administrateurs
                        .findByEmail(identite(emailAuthentifie))
                        .orElseThrow(() -> new AccesInterditException("Administrateur requis"));
        Formation f = reference(formations.findForModification(idValide(id)));
        etat(f.getStatut() == StatutPublication.PUBLIEE, "Formation non publiée");
        f.setStatut(StatutPublication.DEPUBLIEE);
        return formations.saveAndFlush(f);
    }

    private void verifierProgramme(Formation formation) {
        var programme = modules.findByFormationIdOrderByOrdreAsc(formation.getId());
        etat(!programme.isEmpty(), "Un programme est requis avant publication");
        int ordre = 1;
        for (Module module : programme) {
            exiger(
                    module.getOrdre() == ordre++ && module.getDureeHeures() > 0,
                    "Ordre ou durée de module invalide");
            texte(module.getTitre(), 150);
            texte(module.getDescription(), Integer.MAX_VALUE);
        }
    }
}
