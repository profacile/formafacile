package be.profacile.formafacile.rest.dto.request;

import be.profacile.formafacile.domain.model.Format;
import be.profacile.formafacile.domain.model.Niveau;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import java.math.BigDecimal;

/** DTO HTTP d’entrée ; le mapper REST ne copie que les champs autorisés. */
public record EditionFormationRequest(
        @Size(max = 150) @Pattern(regexp = "(?s).*\\S.*") String titre,
        @Size(max = 120) @Pattern(regexp = "(?s).*\\S.*") String slug,
        @Size(max = 300) @Pattern(regexp = "(?s).*\\S.*") String descriptionCourte,
        @Pattern(regexp = "(?s).*\\S.*") String descriptionDetaillee,
        Niveau niveau,
        @Positive Integer dureeHeures,
        Format format,
        @DecimalMin("0") @Digits(integer = 8, fraction = 2) BigDecimal prixIndicatif,
        String prerequis,
        @Pattern(regexp = "(?s).*\\S.*") String objectifs,
        @Size(max = 255) @Pattern(regexp = "(?s).*\\S.*") String publicCible,
        @Positive Long categorieId,
        @Positive Long formateurId
) {}
