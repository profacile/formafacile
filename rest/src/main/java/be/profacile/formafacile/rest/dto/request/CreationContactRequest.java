package be.profacile.formafacile.rest.dto.request;


/** DTO HTTP d’entrée ; le mapper REST ne copie que les champs autorisés. */
public record CreationContactRequest(String nom, String email, String sujet, String message) {
}
