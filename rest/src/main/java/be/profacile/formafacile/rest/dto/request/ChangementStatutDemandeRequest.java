package be.profacile.formafacile.rest.dto.request;

import be.profacile.formafacile.domain.model.StatutDemande;
import jakarta.validation.constraints.NotNull;

/** Action : les scalaires validés sont passés au service, sans entité artificielle. */
public record ChangementStatutDemandeRequest(
        @NotNull StatutDemande statut,
        String motif
) {}
