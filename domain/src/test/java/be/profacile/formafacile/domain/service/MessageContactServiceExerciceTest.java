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
class MessageContactServiceExerciceTest {
    private final MessageContactRepository messages = mock(MessageContactRepository.class);
    private final AdministrateurRepository administrateurs = mock(AdministrateurRepository.class);
    private final MessageContactService service = new MessageContactServiceImpl(messages, administrateurs);

    @Test
    void contactInitialNonTraiteEtDateServeur() {
        echo(messages);
        var d=new MessageContact();
        d.setNom("Exemple");
        d.setEmail("visiteur@example.invalid");
        d.setSujet("Formation");
        d.setMessage("Question fictive");
        d.setTraite(true);
        var r=service.creer(d);
        assertFalse(r.getTraite());
        assertNull(r.getAdministrateur());
        assertNotNull(r.getDateEnvoi());
        avecEcriture(messages);
    }

    @Test
    void traitementReserveAdmin() {
        assertThrows(AccesInterditException.class,()->service.traiter(1L,EMAIL));
        sansEcriture(messages);
    }

    @Test
    void lectureMessagesReserveeAdmin() {
        assertThrows(AccesInterditException.class,()->service.rechercherNonTraites(EMAIL));
        verifyNoInteractions(messages);
    }
}
