package be.profacile.formafacile.rest.mapper;

import static org.junit.jupiter.api.Assertions.*;

import be.profacile.formafacile.rest.dto.request.*;

import org.junit.jupiter.api.Test;

class FormationMapperContratTest {

    @Test
    void leMappingConserveLaSaisieSansCreerIdentiteNiDroits() {
        var request =
                new EditionFormationRequest(
                        "Exemple",
                        "Exemple",
                        "Exemple",
                        "Exemple",
                        be.profacile.formafacile.domain.model.Niveau.values()[0],
                        2,
                        be.profacile.formafacile.domain.model.Format.values()[0],
                        new java.math.BigDecimal("25.00"),
                        "Exemple",
                        "Exemple",
                        "Exemple",
                        10L,
                        10L);
        var entity = new FormationMapper().toEntity(request);
        assertEquals(request.slug(), entity.getSlug());
        assertEquals(request.descriptionCourte(), entity.getDescriptionCourte());
        assertEquals(request.descriptionDetaillee(), entity.getDescriptionDetaillee());
        assertEquals(request.niveau(), entity.getNiveau());
        assertEquals(request.dureeHeures(), entity.getDureeHeures());
        assertEquals(request.format(), entity.getFormat());
        assertEquals(request.prixIndicatif(), entity.getPrixIndicatif());
        assertEquals(request.prerequis(), entity.getPrerequis());
        assertEquals(request.objectifs(), entity.getObjectifs());
        assertEquals(request.publicCible(), entity.getPublicCible());
        assertNull(entity.getId(), "L’identifiant appartient à la persistance, pas au JSON");
        assertEquals(request.titre(), entity.getTitre());
        assertNull(entity.getStatut(), "statut est fixé ou chargé par le service");
    }

    @Test
    void patchVideNeFabriquePasDeValeursDeRemplacement() {
        var r =
                new EditionFormationRequest(
                        null, null, null, null, null, null, null, null, null, null, null, null,
                        null);
        var e = new FormationMapper().toModifications(r);
        assertNull(e.getTitre());
        assertNull(e.getSlug());
        assertNull(e.getPrixIndicatif());
    }
}
