package be.profacile.formafacile.domain.service.command;


/** Données métier : le mapper REST construit cette commande après validation HTTP. */
public record CreationFormateur(String nom, String prenom, String email, String bio) {
}
