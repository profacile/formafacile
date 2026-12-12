package be.profacile.formafacile.domain.service;

import be.profacile.formafacile.domain.security.JetonConnexion;

public interface AuthentificationService {
    JetonConnexion connecter(String email, String motDePasse);
}
