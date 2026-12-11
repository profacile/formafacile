package be.profacile.formafacile.rest.dto.response;

/**
 * Contrat de sortie explicite : aucune entité JPA ni donnée d’authentification.
 */
public record AdministrateurResponse(
        Long id,
        String email,
        String nom
) {
}
