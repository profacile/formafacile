package be.profacile.formafacile.rest.dto.response;



/**
 * Contrat de sortie explicite : aucune entité JPA ni donnée d’authentification.
 */
public record CategorieResponse(
        Long id,
        String libelle
) {
}
