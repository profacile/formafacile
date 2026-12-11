package be.profacile.formafacile.rest.mapper;

import be.profacile.formafacile.domain.model.NoteInterne;
import be.profacile.formafacile.rest.dto.response.NoteInterneResponse;
import org.springframework.stereotype.Component;

@Component
public class NoteInterneMapper {
    public NoteInterneResponse toResponse(NoteInterne entity) {
        if (entity == null) throw new IllegalArgumentException("Entité requise");
        return new NoteInterneResponse(
                entity.getId(),
                entity.getContenu(),
                entity.getDateCreation(),
                entity.getDemande() == null ? null : entity.getDemande().getId(),
                entity.getAdministrateur() == null ? null : entity.getAdministrateur().getId());
    }
}
