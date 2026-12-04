package be.profacile.formafacile.rest.dto.request;

import be.profacile.formafacile.domain.model.Format;

/** DTO HTTP d’entrée ; le mapper REST ne copie que les champs autorisés. */
public record CreationDemandeRequest(String nom, String prenom, String email, String telephone, String entreprise, Integer nbParticipants, Format formatSouhaite, String periodeSouhaitee, String message, Boolean consentementRgpd) {
}
