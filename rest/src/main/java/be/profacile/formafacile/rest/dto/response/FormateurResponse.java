package be.profacile.formafacile.rest.dto.response;

import be.profacile.formafacile.domain.model.*;

import java.time.*;

/**
 * Contrat de sortie explicite : aucune entité JPA ni donnée d’authentification.
 */
public record FormateurResponse(
        Long id,
        String nom,
        String prenom,
        String bio) {
}
