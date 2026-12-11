package be.profacile.formafacile.domain.service.impl;

import static be.profacile.formafacile.domain.service.impl.ReglesMetier.*;

import be.profacile.formafacile.domain.exception.*;
import be.profacile.formafacile.domain.model.*;
import be.profacile.formafacile.domain.model.Formateur;
import be.profacile.formafacile.domain.repository.AdministrateurRepository;
import be.profacile.formafacile.domain.repository.FormateurRepository;
import be.profacile.formafacile.domain.service.FormateurService;

import org.springframework.transaction.annotation.Transactional;

import java.time.*;
import java.util.*;
import java.util.List;

/** Service transactionnel des cas d’utilisation UML. */
@org.springframework.stereotype.Service
@Transactional(readOnly = true)
public class FormateurServiceImpl implements FormateurService {
    private final FormateurRepository formateurs;
    private final AdministrateurRepository administrateurs;

    public FormateurServiceImpl(
            FormateurRepository formateurs, AdministrateurRepository administrateurs) {
        this.formateurs = formateurs;
        this.administrateurs = administrateurs;
    }

    // UML : UC consulter les formateurs du catalogue.
    @Override
    public List<Formateur> rechercher() {
        return formateurs.findAll();
    }

    // UML : UC administrer les formateurs / validation des données.
    @Override
    @Transactional
    public Formateur creer(Formateur donnees, String emailAuthentifie) {
        var admin =
                administrateurs
                        .findByEmail(identite(emailAuthentifie))
                        .orElseThrow(() -> new AccesInterditException("Administrateur requis"));
        exiger(donnees != null, "Formateur requis");
        Formateur f = new Formateur();
        f.setNom(texte(donnees.getNom(), 80));
        f.setPrenom(texte(donnees.getPrenom(), 80));
        f.setEmail(emailValide(donnees.getEmail()));
        f.setBio(donnees.getBio());
        return formateurs.saveAndFlush(f);
    }
}
