package be.profacile.formafacile.rest.mapper;

import be.profacile.formafacile.domain.model.*;
import be.profacile.formafacile.domain.model.Formation;
import be.profacile.formafacile.rest.dto.request.EditionFormationRequest;
import be.profacile.formafacile.rest.dto.response.FormationResponse;

import org.springframework.stereotype.Component;

/** Mapping REST pur : DTO ↔ entité, sans accès à la base. */
@Component
public class FormationMapper {

    public Formation toEntity(EditionFormationRequest request) {
        if (request == null) throw new IllegalArgumentException("DTO requis");
        Formation entity = new Formation();
        entity.setTitre(request.titre());
        entity.setSlug(request.slug());
        entity.setDescriptionCourte(request.descriptionCourte());
        entity.setDescriptionDetaillee(request.descriptionDetaillee());
        entity.setNiveau(request.niveau());
        if (request.dureeHeures() != null) entity.setDureeHeures(request.dureeHeures());
        entity.setFormat(request.format());
        entity.setPrixIndicatif(request.prixIndicatif());
        entity.setPrerequis(request.prerequis());
        entity.setObjectifs(request.objectifs());
        entity.setPublicCible(request.publicCible());
        return entity;
    }

    /** PATCH : les primitives facultatives sont transmises séparément au service. */
    public Formation toModifications(EditionFormationRequest request) {
        if (request == null) throw new IllegalArgumentException("DTO requis");
        Formation entity = new Formation();
        entity.setTitre(request.titre());
        entity.setSlug(request.slug());
        entity.setDescriptionCourte(request.descriptionCourte());
        entity.setDescriptionDetaillee(request.descriptionDetaillee());
        entity.setNiveau(request.niveau());
        entity.setFormat(request.format());
        entity.setPrixIndicatif(request.prixIndicatif());
        entity.setPrerequis(request.prerequis());
        entity.setObjectifs(request.objectifs());
        entity.setPublicCible(request.publicCible());
        return entity;
    }

    public FormationResponse toResponse(Formation entity) {
        if (entity == null) throw new IllegalArgumentException("Entité requise");
        return new FormationResponse(
                entity.getId(),
                entity.getTitre(),
                entity.getSlug(),
                entity.getDescriptionCourte(),
                entity.getDescriptionDetaillee(),
                entity.getNiveau(),
                entity.getDureeHeures(),
                entity.getFormat(),
                entity.getPrixIndicatif(),
                entity.getPrerequis(),
                entity.getObjectifs(),
                entity.getPublicCible(),
                entity.getStatut(),
                entity.getCategorie() == null ? null : entity.getCategorie().getId(),
                entity.getFormateur() == null ? null : entity.getFormateur().getId());
    }
}
