package be.profacile.formafacile.rest.dto.request;

import be.profacile.formafacile.domain.model.Format;

import jakarta.validation.constraints.*;

/** DTO HTTP d’entrée ; le mapper REST ne copie que les champs autorisés. */
public record CreationDemandeRequest(
        @NotBlank @Size(max = 80) String nom,
        @NotBlank @Size(max = 80) String prenom,
        @NotBlank @Email @Size(max = 150) String email,
        @Size(max = 20) String telephone,
        @Size(max = 150) String entreprise,
        @NotNull @Positive Integer nbParticipants,
        @NotNull Format formatSouhaite,
        String periodeSouhaitee,
        String message,
        @NotNull Boolean consentementRgpd) {}
