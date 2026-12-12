package be.profacile.formafacile.domain.service.impl;

import be.profacile.formafacile.domain.exception.AuthentificationException;
import be.profacile.formafacile.domain.repository.AdministrateurRepository;
import be.profacile.formafacile.domain.security.EmissionJeton;
import be.profacile.formafacile.domain.security.JetonConnexion;
import be.profacile.formafacile.domain.security.VerificationMotDePasse;
import be.profacile.formafacile.domain.service.AuthentificationService;

import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Profile("local")
@Transactional(readOnly = true)
public class AuthentificationServiceImpl implements AuthentificationService {
    private final AdministrateurRepository administrateurs;
    private final VerificationMotDePasse verification;
    private final EmissionJeton emission;

    public AuthentificationServiceImpl(
            AdministrateurRepository administrateurs,
            VerificationMotDePasse verification,
            EmissionJeton emission) {
        this.administrateurs = administrateurs;
        this.verification = verification;
        this.emission = emission;
    }

    @Override
    public JetonConnexion connecter(String email, String motDePasse) {
        if (email == null || motDePasse == null || email.isBlank() || motDePasse.isBlank())
            throw new AuthentificationException();
        var admin = administrateurs.findByEmail(email.strip()).orElse(null);
        boolean correct =
                verification.verifier(motDePasse, admin == null ? null : admin.getMotDePasse());
        if (admin == null || !correct) throw new AuthentificationException();
        return emission.emettre(admin.getEmail());
    }
}
