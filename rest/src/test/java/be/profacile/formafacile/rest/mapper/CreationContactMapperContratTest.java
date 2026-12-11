package be.profacile.formafacile.rest.mapper;

import static org.junit.jupiter.api.Assertions.*;

import be.profacile.formafacile.rest.dto.request.*;

import org.junit.jupiter.api.Test;

class MessageContactMapperContratTest {

    @Test
    void leMappingConserveLaSaisieSansCreerIdentiteNiDroits() {
        var request =
                new CreationContactRequest(
                        "Exemple", "visiteur@example.invalid", "Exemple", "Exemple");
        var entity = new MessageContactMapper().toEntity(request);
        assertEquals(request.email(), entity.getEmail());
        assertEquals(request.sujet(), entity.getSujet());
        assertEquals(request.message(), entity.getMessage());
        assertNull(entity.getId(), "L’identifiant appartient à la persistance, pas au JSON");
        assertEquals(request.nom(), entity.getNom());
        assertNull(entity.getDateEnvoi(), "dateEnvoi est fixé ou chargé par le service");
        assertNull(entity.getAdministrateur(), "administrateur est fixé ou chargé par le service");
        assertFalse(entity.getTraite(), "Le visiteur ne marque pas son message traité");
    }
}
