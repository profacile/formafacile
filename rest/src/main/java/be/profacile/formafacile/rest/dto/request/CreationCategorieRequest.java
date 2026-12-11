package be.profacile.formafacile.rest.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

/** Action : les scalaires validés sont passés au service, sans entité artificielle. */
public record CreationCategorieRequest(
        @NotBlank @Size(max = 80) String libelle
) {}
