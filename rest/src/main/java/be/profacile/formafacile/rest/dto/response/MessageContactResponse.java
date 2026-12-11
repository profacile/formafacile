package be.profacile.formafacile.rest.dto.response;


import java.time.LocalDateTime;

/** Contrat de sortie explicite : aucune entité JPA ni donnée d’authentification. */
public record MessageContactResponse(
        Long id,
        String nom,
        String email,
        String sujet,
        String message,
        LocalDateTime dateEnvoi,
        boolean traite
) {}
