package be.profacile.formafacile.domain.dto.request;


/** DTO d’entrée partagé par le contrôleur REST et le service. */
public record CreationContactRequest(String nom, String email, String sujet, String message) {
}
