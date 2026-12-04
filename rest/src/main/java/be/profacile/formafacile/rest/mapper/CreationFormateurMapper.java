package be.profacile.formafacile.rest.mapper;

import be.profacile.formafacile.domain.model.Formateur;
import be.profacile.formafacile.rest.dto.request.CreationFormateurRequest;
import org.springframework.stereotype.Component;

/** Mapping pur : aucune règle métier, aucun accès repository. */
@Component
public class CreationFormateurMapper {

    public Formateur toEntity(CreationFormateurRequest request) {
        if (request == null) throw new IllegalArgumentException("DTO requis");
        Formateur entity = new Formateur();
        entity.setNom(request.nom());
        entity.setPrenom(request.prenom());
        entity.setEmail(request.email());
        entity.setBio(request.bio());
        return entity;
    }
}
