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
class CategorieServiceExerciceTest {
    private final CategorieRepository categories = mock(CategorieRepository.class);
    private final AdministrateurRepository administrateurs = mock(AdministrateurRepository.class);
    private final CategorieService service = new CategorieServiceImpl(categories, administrateurs);

    @Test
    void visiteurLitLeReferentiel() {
        var c=new Categorie();
        c.setLibelle("Java");
        when(categories.findAll()).thenReturn(List.of(c));
        assertEquals(List.of(c),service.rechercher());
    }

    @Test
    void ecritureReserveeAdmin() {
        assertThrows(AccesInterditException.class,()->service.creer("Java",EMAIL));
        sansEcriture(categories);
    }

    @Test
    void doublonInsensibleALaCasseRefuse() {
        when(administrateurs.findByEmail(EMAIL)).thenReturn(Optional.of(admin()));
        when(categories.findByLibelleIgnoreCase("Java")).thenReturn(Optional.of(new Categorie()));
        assertThrows(ConflitMetierException.class,()->service.creer("Java",EMAIL));
        sansEcriture(categories);
    }
}
