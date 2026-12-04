package be.profacile.formafacile.domain.service;

import be.profacile.formafacile.domain.model.*;
import java.time.*;
import java.math.BigDecimal;
import java.util.*;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;
import be.profacile.formafacile.domain.repository.*;
import be.profacile.formafacile.domain.exception.*;
import be.profacile.formafacile.domain.service.impl.*;
import static be.profacile.formafacile.domain.support.ExerciceFixtures.*;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Tag;

/** Contrat exécutable : lancer avec -Pexercices-services. Rouge tant que les TODO manquent. */
@Tag("exercice-services")
class AdministrateurServiceExerciceTest {
    private final AdministrateurRepository administrateurs = mock(AdministrateurRepository.class);
    private final AdministrateurService service = new AdministrateurServiceImpl(administrateurs);

    @Test
    void compteInconnuRefuse() {
        assertThrows(AccesInterditException.class,()->service.consulterCompteConnecte(EMAIL));
    }

    @Test
    void compteConnecteEstCeluiChargeEnBase() {
        var a=admin();
        when(administrateurs.findByEmail(EMAIL)).thenReturn(Optional.of(a));
        assertSame(a,service.consulterCompteConnecte(EMAIL));
    }
}
