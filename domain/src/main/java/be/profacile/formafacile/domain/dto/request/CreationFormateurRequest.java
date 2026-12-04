package be.profacile.formafacile.domain.dto.request;


/** DTO d’entrée partagé par le contrôleur REST et le service. */
public record CreationFormateurRequest(String nom, String prenom, String email, String bio) {
}
