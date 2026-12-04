package be.profacile.formafacile.domain.dto.request;

import be.profacile.formafacile.domain.model.Format;

/** DTO d’entrée partagé par le contrôleur REST et le service. */
public record CreationDemandeRequest(String nom, String prenom, String email, String telephone, String entreprise, Integer nbParticipants, Format formatSouhaite, String periodeSouhaitee, String message, Boolean consentementRgpd) {
}
