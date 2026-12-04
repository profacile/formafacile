package be.profacile.formafacile.rest.mapper;

import be.profacile.formafacile.rest.dto.request.*;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
class CreationFormateurMapperContratTest {

    @Test
    void leMappingConserveLaSaisieSansCreerIdentiteNiDroits() {
        var request = new CreationFormateurRequest("Exemple", "Exemple", "visiteur@example.invalid", "Exemple");
        var entity = new CreationFormateurMapper().toEntity(request);
        assertEquals(request.prenom(), entity.getPrenom());
        assertEquals(request.email(), entity.getEmail());
        assertEquals(request.bio(), entity.getBio());
        assertNull(entity.getId(), "L’identifiant appartient à la persistance, pas au JSON");
        assertEquals(request.nom(), entity.getNom());
    }
}
