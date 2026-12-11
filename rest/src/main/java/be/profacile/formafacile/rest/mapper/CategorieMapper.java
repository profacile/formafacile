package be.profacile.formafacile.rest.mapper;

import be.profacile.formafacile.domain.model.Categorie;
import be.profacile.formafacile.rest.dto.response.CategorieResponse;
import org.springframework.stereotype.Component;

@Component
public class CategorieMapper {
    public CategorieResponse toResponse(Categorie entity) {
        if (entity == null) throw new IllegalArgumentException("Entité requise");
        return new CategorieResponse(entity.getId(), entity.getLibelle());
    }
}
