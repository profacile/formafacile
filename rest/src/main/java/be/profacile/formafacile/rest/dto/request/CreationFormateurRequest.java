package be.profacile.formafacile.rest.dto.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

/** DTO HTTP d’entrée ; le mapper REST ne copie que les champs autorisés. */
public record CreationFormateurRequest(
        @NotBlank @Size(max = 80) String nom,
        @NotBlank @Size(max = 80) String prenom,
        @NotBlank @Email @Size(max = 150) String email,
        String bio
) {}
