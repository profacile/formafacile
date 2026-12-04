package be.profacile.formafacile.rest.mapper;

import be.profacile.formafacile.domain.model.DemandeInscription;
import be.profacile.formafacile.rest.dto.request.CreationDemandeRequest;
import org.springframework.stereotype.Component;

/** Mapping pur : aucune règle métier, aucun accès repository. */
@Component
public class CreationDemandeMapper {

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
        if (request.consentementRgpd() != null) entity.setConsentementRgpd(request.consentementRgpd());
        return entity;
    }
}
