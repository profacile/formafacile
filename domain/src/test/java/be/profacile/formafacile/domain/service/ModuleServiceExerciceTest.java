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
class ModuleServiceExerciceTest {
    private final ModuleRepository modules = mock(ModuleRepository.class);
    private final FormationRepository formations = mock(FormationRepository.class);
    private final AdministrateurRepository administrateurs = mock(AdministrateurRepository.class);
    private final ModuleService service = new ModuleServiceImpl(modules, formations, administrateurs);

    @Test
    void moduleDeDureeNulleRefuseSansEcriture() {
        when(administrateurs.findByEmail(EMAIL)).thenReturn(Optional.of(admin()));
        when(formations.findById(1L)).thenReturn(Optional.of(formation()));
        var m=new be.profacile.formafacile.domain.model.Module();
        m.setOrdre(1);
        m.setTitre("Module");
        m.setDescription("Contenu");
        m.setDureeHeures(0);
        assertThrows(IllegalArgumentException.class,()->service.ajouter(1L,m,EMAIL));
        sansEcriture(modules);
    }

    @Test
    void programmeBrouillonNonPublic() {
        when(formations.findById(1L)).thenReturn(Optional.of(formation()));
        assertThrows(AccesInterditException.class,()->service.rechercherPourFormation(1L,EMAIL));
    }
}
