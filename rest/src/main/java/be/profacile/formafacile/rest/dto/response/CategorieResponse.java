package be.profacile.formafacile.rest.dto.response;

import be.profacile.formafacile.domain.model.*;

import java.time.*;

/**
 * Contrat de sortie explicite : aucune entité JPA ni donnée d’authentification.
 */
public record CategorieResponse(
        Long id,
        String libelle
) {
}
