package be.profacile.formafacile.rest.mapper;

import be.profacile.formafacile.domain.model.*;
import be.profacile.formafacile.domain.model.MessageContact;
import be.profacile.formafacile.rest.dto.request.CreationContactRequest;
import be.profacile.formafacile.rest.dto.response.MessageContactResponse;

import org.springframework.stereotype.Component;

/** Mapping REST pur : DTO ↔ entité, sans accès à la base. */
@Component
public class MessageContactMapper {

    public MessageContact toEntity(CreationContactRequest request) {
        if (request == null) throw new IllegalArgumentException("DTO requis");
        MessageContact entity = new MessageContact();
        entity.setNom(request.nom());
        entity.setEmail(request.email());
        entity.setSujet(request.sujet());
        entity.setMessage(request.message());
        return entity;
    }

    public MessageContactResponse toResponse(MessageContact entity) {
        if (entity == null) throw new IllegalArgumentException("Entité requise");
        return new MessageContactResponse(
                entity.getId(),
                entity.getNom(),
                entity.getEmail(),
                entity.getSujet(),
                entity.getMessage(),
                entity.getDateEnvoi(),
                entity.getTraite());
    }

    /** Réponse des formulaires publics ; les données de suivi restent administratives. */
    public be.profacile.formafacile.rest.dto.response.MessageContactAccuseResponse toAccuse(
            MessageContact entity) {
        return new be.profacile.formafacile.rest.dto.response.MessageContactAccuseResponse(
                entity.getId(), entity.getDateEnvoi());
    }
}
