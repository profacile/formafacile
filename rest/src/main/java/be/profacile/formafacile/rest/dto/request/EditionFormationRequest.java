package be.profacile.formafacile.rest.dto.request;

import be.profacile.formafacile.domain.model.Format;
import be.profacile.formafacile.domain.model.Niveau;
import java.math.BigDecimal;

/** DTO HTTP d’entrée ; le mapper REST ne copie que les champs autorisés. */
public record EditionFormationRequest(String titre, String slug, String descriptionCourte, String descriptionDetaillee, Niveau niveau, Integer dureeHeures, Format format, BigDecimal prixIndicatif, String prerequis, String objectifs, String publicCible, Long categorieId, Long formateurId) {
}
