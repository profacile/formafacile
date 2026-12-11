package be.profacile.formafacile.domain.service.impl;

import static be.profacile.formafacile.domain.service.impl.ReglesMetier.*;

import be.profacile.formafacile.domain.exception.*;
import be.profacile.formafacile.domain.model.*;
import be.profacile.formafacile.domain.model.Administrateur;
import be.profacile.formafacile.domain.repository.AdministrateurRepository;
import be.profacile.formafacile.domain.service.AdministrateurService;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.*;
import java.util.*;

/** Service transactionnel des cas d’utilisation UML. */
@Service
@Transactional(readOnly = true)
public class AdministrateurServiceImpl implements AdministrateurService {
    private final AdministrateurRepository administrateurs;

    public AdministrateurServiceImpl(AdministrateurRepository administrateurs) {
        this.administrateurs = administrateurs;
    }

    // UML : Acteur administrateur / contrôle d’accès commun.
    @Override
    public Administrateur consulterCompteConnecte(String emailAuthentifie) {
        var admin =
                administrateurs
                        .findByEmail(identite(emailAuthentifie))
                        .orElseThrow(() -> new AccesInterditException("Administrateur requis"));
        return admin;
    }
}
