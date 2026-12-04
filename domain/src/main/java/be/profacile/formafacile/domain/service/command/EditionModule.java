package be.profacile.formafacile.domain.service.command;


/** Données métier : le mapper REST construit cette commande après validation HTTP. */
public record EditionModule(Integer ordre, String titre, String description, Integer dureeHeures) {
}
