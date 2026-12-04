package be.profacile.formafacile.rest.mapper;

import be.profacile.formafacile.domain.model.Module;
import be.profacile.formafacile.rest.dto.request.EditionModuleRequest;
import org.springframework.stereotype.Component;

/** Mapping pur : aucune règle métier, aucun accès repository. */
@Component
public class EditionModuleMapper {

    public Module toEntity(EditionModuleRequest request) {
        if (request == null) throw new IllegalArgumentException("DTO requis");
        Module entity = new Module();
        if (request.ordre() != null) entity.setOrdre(request.ordre());
        entity.setTitre(request.titre());
        entity.setDescription(request.description());
        if (request.dureeHeures() != null) entity.setDureeHeures(request.dureeHeures());
        return entity;
    }
}
