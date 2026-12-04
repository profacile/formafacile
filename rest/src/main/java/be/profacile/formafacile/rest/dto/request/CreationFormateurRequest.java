package be.profacile.formafacile.rest.dto.request;


/** DTO HTTP d’entrée ; le mapper REST ne copie que les champs autorisés. */
public record CreationFormateurRequest(String nom, String prenom, String email, String bio) {
}
