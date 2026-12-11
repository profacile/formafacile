package be.profacile.formafacile.domain.service.impl;

import static be.profacile.formafacile.domain.service.impl.ReglesMetier.*;

import be.profacile.formafacile.domain.exception.*;
import be.profacile.formafacile.domain.model.*;
import be.profacile.formafacile.domain.model.Categorie;
import be.profacile.formafacile.domain.repository.AdministrateurRepository;
import be.profacile.formafacile.domain.repository.CategorieRepository;
import be.profacile.formafacile.domain.service.CategorieService;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.*;
import java.util.*;
import java.util.List;

/** Service transactionnel des cas d’utilisation UML. */
@Service
@Transactional(readOnly = true)
public class CategorieServiceImpl implements CategorieService {
    private final CategorieRepository categories;
    private final AdministrateurRepository administrateurs;

    public CategorieServiceImpl(
            CategorieRepository categories, AdministrateurRepository administrateurs) {
        this.categories = categories;
        this.administrateurs = administrateurs;
    }

    // UML : UC catalogue / référentiel des catégories.
    @Override
    public List<Categorie> rechercher() {
        return categories.findAll();
    }

    // UML : UC administrer le catalogue / alternative doublon.
    @Override
    @Transactional
    public Categorie creer(String libelle, String emailAuthentifie) {
        var admin =
                administrateurs
                        .findByEmail(identite(emailAuthentifie))
                        .orElseThrow(() -> new AccesInterditException("Administrateur requis"));
        String valeur = texte(libelle, 80);
        etat(categories.findByLibelleIgnoreCase(valeur).isEmpty(), "Catégorie déjà existante");
        Categorie c = new Categorie();
        c.setLibelle(valeur);
        return categories.saveAndFlush(c);
    }
}
