package be.profacile.formafacile.domain.service.impl;

import be.profacile.formafacile.domain.model.Administrateur;
import be.profacile.formafacile.domain.repository.AdministrateurRepository;
import be.profacile.formafacile.domain.service.InitialisationLocaleService;

import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Profile("local")
public class InitialisationLocaleServiceImpl implements InitialisationLocaleService {
    private final AdministrateurRepository administrateurs;

    public InitialisationLocaleServiceImpl(AdministrateurRepository administrateurs) {
        this.administrateurs = administrateurs;
    }

    @Override
    @Transactional
    public void initialiser(String hash) {
        if (hash == null || !hash.startsWith("$2"))
            throw new IllegalArgumentException("Hash BCrypt requis");
        if (administrateurs.findByEmail("admin@example.invalid").isPresent()) return;
        Administrateur a = new Administrateur();
        a.setEmail("admin@example.invalid");
        a.setNom("Administrateur fictif");
        a.setMotDePasse(hash);
        administrateurs.saveAndFlush(a);
    }
}
