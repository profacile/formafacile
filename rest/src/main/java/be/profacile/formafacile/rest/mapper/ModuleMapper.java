package be.profacile.formafacile.rest.mapper;

import be.profacile.formafacile.domain.model.*;
import be.profacile.formafacile.domain.model.Module;
import be.profacile.formafacile.rest.dto.request.EditionModuleRequest;
import be.profacile.formafacile.rest.dto.response.ModuleResponse;

import org.springframework.stereotype.Component;

/** Mapping REST pur : DTO ↔ entité, sans accès à la base. */
@Component
public class ModuleMapper {

    public Module toEntity(EditionModuleRequest request) {
        if (request == null) throw new IllegalArgumentException("DTO requis");
        Module entity = new Module();
        if (request.ordre() != null) entity.setOrdre(request.ordre());
        entity.setTitre(request.titre());
        entity.setDescription(request.description());
        if (request.dureeHeures() != null) entity.setDureeHeures(request.dureeHeures());
        return entity;
    }

    public ModuleResponse toResponse(Module entity) {
        if (entity == null) throw new IllegalArgumentException("Entité requise");
        return new ModuleResponse(
                entity.getId(),
                entity.getOrdre(),
                entity.getTitre(),
                entity.getDescription(),
                entity.getDureeHeures(),
                entity.getFormation() == null ? null : entity.getFormation().getId());
    }
}
