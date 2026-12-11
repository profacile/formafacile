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
class DemandeInscriptionServiceExerciceTest {
    private final DemandeInscriptionRepository demandes = mock(DemandeInscriptionRepository.class);
    private final FormationRepository formations = mock(FormationRepository.class);
    private final AdministrateurRepository administrateurs = mock(AdministrateurRepository.class);
    private final NoteInterneRepository notes = mock(NoteInterneRepository.class);
    private final DemandeInscriptionService service =
            new DemandeInscriptionServiceImpl(demandes, formations, administrateurs, notes);

    @Test
    void demandeExigeConsentement() {
        var f = formation();
        f.setStatut(StatutPublication.PUBLIEE);
        when(formations.findById(1L)).thenReturn(Optional.of(f));
        org.mockito.Mockito.lenient()
                .when(formations.findForModification(1L))
                .thenReturn(Optional.of(f));
        var d = demande();
        d.setConsentementRgpd(false);
        assertThrows(IllegalArgumentException.class, () -> service.creer(1L, d));
        sansEcriture(demandes);
    }

    @Test
    void demandeNouvelleFixeeParServeur() {
        var f = formation();
        f.setStatut(StatutPublication.PUBLIEE);
        when(formations.findById(1L)).thenReturn(Optional.of(f));
        org.mockito.Mockito.lenient()
                .when(formations.findForModification(1L))
                .thenReturn(Optional.of(f));
        echo(demandes);
        var d = demande();
        d.setStatut(StatutDemande.CONFIRMEE);
        var r = service.creer(1L, d);
        assertEquals(StatutDemande.NOUVELLE, r.getStatut());
        assertNotNull(r.getDateDemande());
        assertSame(f, r.getFormation());
        avecEcriture(demandes);
    }

    @Test
    void plusDeCinqParticipantsExigeEntreprise() {
        var f = formation();
        f.setStatut(StatutPublication.PUBLIEE);
        when(formations.findById(1L)).thenReturn(Optional.of(f));
        org.mockito.Mockito.lenient()
                .when(formations.findForModification(1L))
                .thenReturn(Optional.of(f));
        var d = demande();
        d.setNbParticipants(6);
        assertThrows(IllegalArgumentException.class, () -> service.creer(1L, d));
        sansEcriture(demandes);
    }

    @Test
    void clotureeNePeutPlusEtreAnnulee() {
        when(administrateurs.findByEmail(EMAIL)).thenReturn(Optional.of(admin()));
        var d = demande();
        d.setStatut(StatutDemande.CLOTUREE);
        when(demandes.findById(1L)).thenReturn(Optional.of(d));
        org.mockito.Mockito.lenient()
                .when(demandes.findForModification(1L))
                .thenReturn(Optional.of(d));
        assertThrows(
                ConflitMetierException.class,
                () -> service.changerStatut(1L, StatutDemande.ANNULEE, "Motif", EMAIL));
        sansEcriture(demandes);
        sansEcriture(notes);
    }

    @Test
    void listeDesDemandesReserveeAdmin() {
        assertThrows(AccesInterditException.class, () -> service.rechercher(null, EMAIL));
        verifyNoInteractions(demandes);
    }
}
