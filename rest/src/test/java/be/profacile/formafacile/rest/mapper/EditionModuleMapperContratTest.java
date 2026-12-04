package be.profacile.formafacile.rest.mapper;

import be.profacile.formafacile.rest.dto.request.*;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
class EditionModuleMapperContratTest {

    @Test
    void leMappingConserveLaSaisieSansCreerIdentiteNiDroits() {
        var request = new EditionModuleRequest(2, "Exemple", "Exemple", 2);
        var entity = new EditionModuleMapper().toEntity(request);
        assertEquals(request.titre(), entity.getTitre());
        assertEquals(request.description(), entity.getDescription());
        assertEquals(request.dureeHeures(), entity.getDureeHeures());
        assertNull(entity.getId(), "L’identifiant appartient à la persistance, pas au JSON");
        assertEquals(request.ordre(), entity.getOrdre());
        assertNull(entity.getFormation(), "formation est fixé ou chargé par le service");
    }
}
