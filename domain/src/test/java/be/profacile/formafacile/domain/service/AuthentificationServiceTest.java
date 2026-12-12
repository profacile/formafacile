package be.profacile.formafacile.domain.service;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import be.profacile.formafacile.domain.exception.AuthentificationException;
import be.profacile.formafacile.domain.model.Administrateur;
import be.profacile.formafacile.domain.repository.AdministrateurRepository;
import be.profacile.formafacile.domain.security.EmissionJeton;
import be.profacile.formafacile.domain.security.JetonConnexion;
import be.profacile.formafacile.domain.security.VerificationMotDePasse;
import be.profacile.formafacile.domain.service.impl.AuthentificationServiceImpl;

import org.junit.jupiter.api.Test;

import java.util.Optional;

class AuthentificationServiceTest {
    final AdministrateurRepository admins = mock(AdministrateurRepository.class);
    final VerificationMotDePasse verification = mock(VerificationMotDePasse.class);
    final EmissionJeton emission = mock(EmissionJeton.class);
    final AuthentificationService service =
            new AuthentificationServiceImpl(admins, verification, emission);

    @Test
    void compteAbsentEtMotDePasseIncorrectNeProduisentPasDeJeton() {
        when(admins.findByEmail("absent@example.invalid")).thenReturn(Optional.empty());
        assertThrows(
                AuthentificationException.class,
                () -> service.connecter("absent@example.invalid", "saisie"));
        verify(verification).verifier("saisie", null);
        verifyNoInteractions(emission);
        Administrateur a = new Administrateur();
        a.setEmail("admin@example.invalid");
        a.setMotDePasse("hash");
        when(admins.findByEmail(a.getEmail())).thenReturn(Optional.of(a));
        when(verification.verifier("incorrect", "hash")).thenReturn(false);
        assertThrows(
                AuthentificationException.class,
                () -> service.connecter(a.getEmail(), "incorrect"));
        verifyNoInteractions(emission);
    }

    @Test
    void leJetonUtiliseLeCompteReluEnBase() {
        Administrateur a = new Administrateur();
        a.setEmail("admin@example.invalid");
        a.setMotDePasse("hash");
        when(admins.findByEmail(a.getEmail())).thenReturn(Optional.of(a));
        when(verification.verifier("saisie", "hash")).thenReturn(true);
        var attendu = new JetonConnexion("jeton-fictif", 900);
        when(emission.emettre(a.getEmail())).thenReturn(attendu);
        assertSame(attendu, service.connecter(" admin@example.invalid ", "saisie"));
        verify(emission).emettre(a.getEmail());
    }

    @Test
    void saisieAbsenteRefuseeAvantAccesBase() {
        assertThrows(AuthentificationException.class, () -> service.connecter(null, "x"));
        assertThrows(
                AuthentificationException.class,
                () -> service.connecter("admin@example.invalid", " "));
        verifyNoInteractions(admins, verification, emission);
    }
}
