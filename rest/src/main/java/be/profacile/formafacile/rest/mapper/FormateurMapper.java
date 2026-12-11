package be.profacile.formafacile.rest.mapper;

import be.profacile.formafacile.domain.model.*;
import be.profacile.formafacile.domain.model.Formateur;
import be.profacile.formafacile.rest.dto.request.CreationFormateurRequest;
import be.profacile.formafacile.rest.dto.response.FormateurResponse;

import org.springframework.stereotype.Component;

/** Mapping REST pur : DTO ↔ entité, sans accès à la base. */
@Component
public class FormateurMapper {

    public Formateur toEntity(CreationFormateurRequest request) {
        if (request == null) throw new IllegalArgumentException("DTO requis");
        Formateur entity = new Formateur();
        entity.setNom(request.nom());
        entity.setPrenom(request.prenom());
        entity.setEmail(request.email());
        entity.setBio(request.bio());
        return entity;
    }

    public FormateurResponse toResponse(Formateur entity) {
        if (entity == null) throw new IllegalArgumentException("Entité requise");
        return new FormateurResponse(
                entity.getId(), entity.getNom(), entity.getPrenom(), entity.getBio());
    }
}
