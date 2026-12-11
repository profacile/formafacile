package be.profacile.formafacile.rest.dto.response;

import java.time.LocalDateTime;

public record MessageContactAccuseResponse(
        Long id,
        LocalDateTime dateEnvoi
) {}
