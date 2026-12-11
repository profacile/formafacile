package be.profacile.formafacile.rest.dto.request;

import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

/** DTO HTTP d’entrée ; le mapper REST ne copie que les champs autorisés. */
public record EditionModuleRequest(
        @Positive Integer ordre,
        @Size(max = 150) @Pattern(regexp = "(?s).*\\S.*") String titre,
        @Pattern(regexp = "(?s).*\\S.*") String description,
        @Positive Integer dureeHeures
) {}
