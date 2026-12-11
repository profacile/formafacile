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
class FormateurServiceExerciceTest {
    private final FormateurRepository formateurs = mock(FormateurRepository.class);
    private final AdministrateurRepository administrateurs = mock(AdministrateurRepository.class);
    private final FormateurService service = new FormateurServiceImpl(formateurs, administrateurs);

    @Test
    void adminCreeUnProfilFormateur() {
        when(administrateurs.findByEmail(EMAIL)).thenReturn(Optional.of(admin()));
        echo(formateurs);
        var f = new Formateur();
        f.setNom("Exemple");
        f.setPrenom("Formateur");
        f.setEmail("formateur@example.invalid");
        assertEquals("Exemple", service.creer(f, EMAIL).getNom());
        avecEcriture(formateurs);
    }

    @Test
    void compteNonAdminRefuseSansEcriture() {
        assertThrows(AccesInterditException.class, () -> service.creer(new Formateur(), EMAIL));
        sansEcriture(formateurs);
    }

    @Test
    void lecturePubliqueRetourneLesFormateurs() {
        var f = new Formateur();
        f.setNom("Exemple");
        when(formateurs.findAll()).thenReturn(List.of(f));
        assertEquals(List.of(f), service.rechercher());
    }
}
