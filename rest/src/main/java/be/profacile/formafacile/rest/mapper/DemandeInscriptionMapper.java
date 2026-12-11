package be.profacile.formafacile.rest.mapper;

import be.profacile.formafacile.domain.model.*;
import be.profacile.formafacile.domain.model.DemandeInscription;
import be.profacile.formafacile.rest.dto.request.CreationDemandeRequest;
import be.profacile.formafacile.rest.dto.response.DemandeInscriptionResponse;

import org.springframework.stereotype.Component;

/** Mapping REST pur : DTO ↔ entité, sans accès à la base. */
@Component
public class DemandeInscriptionMapper {

    public DemandeInscription toEntity(CreationDemandeRequest request) {
        if (request == null) throw new IllegalArgumentException("DTO requis");
        DemandeInscription entity = new DemandeInscription();
        entity.setNom(request.nom());
        entity.setPrenom(request.prenom());
        entity.setEmail(request.email());
        entity.setTelephone(request.telephone());
        entity.setEntreprise(request.entreprise());
        if (request.nbParticipants() != null) entity.setNbParticipants(request.nbParticipants());
        entity.setFormatSouhaite(request.formatSouhaite());
        entity.setPeriodeSouhaitee(request.periodeSouhaitee());
        entity.setMessage(request.message());
        if (request.consentementRgpd() != null)
            entity.setConsentementRgpd(request.consentementRgpd());
        return entity;
    }

    public DemandeInscriptionResponse toResponse(DemandeInscription entity) {
        if (entity == null) throw new IllegalArgumentException("Entité requise");
        return new DemandeInscriptionResponse(
                entity.getId(),
                entity.getNom(),
                entity.getPrenom(),
                entity.getEmail(),
                entity.getTelephone(),
                entity.getEntreprise(),
                entity.getNbParticipants(),
                entity.getFormatSouhaite(),
                entity.getPeriodeSouhaitee(),
                entity.getMessage(),
                entity.getConsentementRgpd(),
                entity.getDateDemande(),
                entity.getStatut(),
                entity.getFormation() == null ? null : entity.getFormation().getId());
    }

    /** Réponse des formulaires publics ; les données de suivi restent administratives. */
    public be.profacile.formafacile.rest.dto.response.DemandeInscriptionAccuseResponse toAccuse(
            DemandeInscription entity) {
        return new be.profacile.formafacile.rest.dto.response.DemandeInscriptionAccuseResponse(
                entity.getId(), entity.getDateDemande());
    }
}
