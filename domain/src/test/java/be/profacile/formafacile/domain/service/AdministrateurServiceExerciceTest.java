package be.profacile.formafacile.domain.service;

import static be.profacile.formafacile.domain.support.ExerciceFixtures.*;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import be.profacile.formafacile.domain.exception.*;
import be.profacile.formafacile.domain.model.*;
import be.profacile.formafacile.domain.repository.*;
import be.profacile.formafacile.domain.service.impl.*;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import java.time.*;
import java.util.*;

/** Contrat de régression métier, exécuté dans le build standard. */
@Tag("exercice-services")
class AdministrateurServiceExerciceTest {
    private final AdministrateurRepository administrateurs = mock(AdministrateurRepository.class);
    private final AdministrateurService service = new AdministrateurServiceImpl(administrateurs);

    @Test
    void compteInconnuRefuse() {
        assertThrows(AccesInterditException.class, () -> service.consulterCompteConnecte(EMAIL));
    }

    @Test
    void compteConnecteEstCeluiChargeEnBase() {
        var a = admin();
        when(administrateurs.findByEmail(EMAIL)).thenReturn(Optional.of(a));
        assertSame(a, service.consulterCompteConnecte(EMAIL));
    }
}
