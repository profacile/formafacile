package be.profacile.formafacile.domain.service.command;


/** Données métier : le mapper REST construit cette commande après validation HTTP. */
public record CreationContact(String nom, String email, String sujet, String message) {
}
