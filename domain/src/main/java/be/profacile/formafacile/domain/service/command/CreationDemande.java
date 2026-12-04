package be.profacile.formafacile.domain.service.command;

import be.profacile.formafacile.domain.model.Format;

/** Données métier : le mapper REST construit cette commande après validation HTTP. */
public record CreationDemande(String nom, String prenom, String email, String telephone, String entreprise, Integer nbParticipants, Format formatSouhaite, String periodeSouhaitee, String message, Boolean consentementRgpd) {
}
