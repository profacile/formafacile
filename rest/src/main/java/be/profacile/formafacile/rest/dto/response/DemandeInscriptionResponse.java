package be.profacile.formafacile.rest.dto.response;

import be.profacile.formafacile.domain.model.*;

import java.time.*;

/** Contrat de sortie explicite : aucune entité JPA ni donnée d’authentification. */
public record DemandeInscriptionResponse(
        Long id,
        String nom,
        String prenom,
        String email,
        String telephone,
        String entreprise,
        int nbParticipants,
        Format formatSouhaite,
        String periodeSouhaitee,
        String message,
        boolean consentementRgpd,
        LocalDateTime dateDemande,
        StatutDemande statut,
        Long formationId) {}
