package be.profacile.formafacile.rest.mapper;

import be.profacile.formafacile.domain.security.JetonConnexion;
import be.profacile.formafacile.rest.dto.response.ConnexionResponse;

import org.springframework.stereotype.Component;

@Component
public class AuthentificationMapper {
    public ConnexionResponse toResponse(JetonConnexion jeton) {
        return new ConnexionResponse(jeton.valeur(), "Bearer", jeton.dureeSecondes());
    }
}
