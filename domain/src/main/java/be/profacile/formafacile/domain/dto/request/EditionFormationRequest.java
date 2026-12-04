package be.profacile.formafacile.domain.dto.request;

import be.profacile.formafacile.domain.model.Format;
import be.profacile.formafacile.domain.model.Niveau;
import java.math.BigDecimal;

/** DTO d’entrée partagé par le contrôleur REST et le service. */
public record EditionFormationRequest(String titre, String slug, String descriptionCourte, String descriptionDetaillee, Niveau niveau, Integer dureeHeures, Format format, BigDecimal prixIndicatif, String prerequis, String objectifs, String publicCible, Long categorieId, Long formateurId) {
}
