package be.profacile.formafacile.rest.mapper;

import be.profacile.formafacile.domain.model.Formation;
import be.profacile.formafacile.rest.dto.request.EditionFormationRequest;
import org.springframework.stereotype.Component;

/** Mapping pur : aucune règle métier, aucun accès repository. */
@Component
public class EditionFormationMapper {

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
}
