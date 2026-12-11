package be.profacile.formafacile.rest.dto.response;

import be.profacile.formafacile.domain.model.*;

import java.time.*;

/** Contrat de sortie explicite : aucune entité JPA ni donnée d’authentification. */
public record ModuleResponse(
        Long id, int ordre, String titre, String description, int dureeHeures, Long formationId) {}
