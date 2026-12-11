package be.profacile.formafacile.rest.dto.response;

import be.profacile.formafacile.domain.model.*;

import java.time.*;

/** Contrat de sortie explicite : aucune entité JPA ni donnée d’authentification. */
public record NoteInterneResponse(
        Long id,
        String contenu,
        LocalDateTime dateCreation,
        Long demandeId,
        Long administrateurId) {}
