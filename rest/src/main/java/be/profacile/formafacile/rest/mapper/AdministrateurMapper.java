package be.profacile.formafacile.rest.mapper;

import be.profacile.formafacile.domain.model.Administrateur;
import be.profacile.formafacile.rest.dto.response.AdministrateurResponse;
import org.springframework.stereotype.Component;

@Component
public class AdministrateurMapper {
    public AdministrateurResponse toResponse(Administrateur entity) {
        if (entity == null) throw new IllegalArgumentException("Entité requise");
        return new AdministrateurResponse(entity.getId(), entity.getEmail(), entity.getNom());
    }
}
