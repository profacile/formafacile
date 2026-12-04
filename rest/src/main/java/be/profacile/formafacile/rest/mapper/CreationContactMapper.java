package be.profacile.formafacile.rest.mapper;

import be.profacile.formafacile.domain.model.MessageContact;
import be.profacile.formafacile.rest.dto.request.CreationContactRequest;
import org.springframework.stereotype.Component;

/** Mapping pur : aucune règle métier, aucun accès repository. */
@Component
public class CreationContactMapper {

    public MessageContact toEntity(CreationContactRequest request) {
        if (request == null) throw new IllegalArgumentException("DTO requis");
        MessageContact entity = new MessageContact();
        entity.setNom(request.nom());
        entity.setEmail(request.email());
        entity.setSujet(request.sujet());
        entity.setMessage(request.message());
        return entity;
    }
}
