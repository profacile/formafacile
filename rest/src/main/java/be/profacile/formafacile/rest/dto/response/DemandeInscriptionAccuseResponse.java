package be.profacile.formafacile.rest.dto.response;

import java.time.LocalDateTime;

public record DemandeInscriptionAccuseResponse(
        Long id,
        LocalDateTime dateDemande
) {}
