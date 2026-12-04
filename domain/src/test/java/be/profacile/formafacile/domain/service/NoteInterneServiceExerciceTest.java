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
class NoteInterneServiceExerciceTest {
    private final NoteInterneRepository notes = mock(NoteInterneRepository.class);
    private final DemandeInscriptionRepository demandes = mock(DemandeInscriptionRepository.class);
    private final AdministrateurRepository administrateurs = mock(AdministrateurRepository.class);
    private final NoteInterneService service = new NoteInterneServiceImpl(notes, demandes, administrateurs);

    @Test
    void visiteurNeLitJamaisLesNotes() {
        assertThrows(AccesInterditException.class,()->service.rechercher(1L,EMAIL));
        verifyNoInteractions(notes);
    }

    @Test
    void noteRecupereAuteurEtDateServeur() {
        var a=admin();
        var d=demande();
        when(administrateurs.findByEmail(EMAIL)).thenReturn(Optional.of(a));
        when(demandes.findById(1L)).thenReturn(Optional.of(d));
        echo(notes);
        var r=service.ajouter(1L,"Suivi fictif",EMAIL);
        assertSame(a,r.getAdministrateur());
        assertSame(d,r.getDemande());
        assertNotNull(r.getDateCreation());
        avecEcriture(notes);
    }
}
