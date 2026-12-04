package be.profacile.formafacile.rest.mapper;

import be.profacile.formafacile.rest.dto.request.*;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
class EditionFormationMapperContratTest {

    @Test
    void leMappingConserveLaSaisieSansCreerIdentiteNiDroits() {
        var request = new EditionFormationRequest("Exemple", "Exemple", "Exemple", "Exemple", be.profacile.formafacile.domain.model.Niveau.values()[0], 2, be.profacile.formafacile.domain.model.Format.values()[0], new java.math.BigDecimal("25.00"), "Exemple", "Exemple", "Exemple", 10L, 10L);
        var entity = new EditionFormationMapper().toEntity(request);
        assertNull(entity.getId(), "L’identifiant appartient à la persistance, pas au JSON");
        assertEquals(request.titre(), entity.getTitre());
        assertNull(entity.getStatut(), "statut est fixé ou chargé par le service");
    }

    @Test
    void patchVideNeFabriquePasDeValeursDeRemplacement() {
        var r = new EditionFormationRequest(null, null, null, null, null, null, null, null, null, null, null, null, null);
        var e = new EditionFormationMapper().toModifications(r);
        assertNull(e.getTitre());
        assertNull(e.getSlug());
        assertNull(e.getPrixIndicatif());
    }
}
