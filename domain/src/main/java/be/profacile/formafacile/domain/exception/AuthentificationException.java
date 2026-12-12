package be.profacile.formafacile.domain.exception;

public class AuthentificationException extends RuntimeException {
    public AuthentificationException() {
        super("Identifiants invalides");
    }
}
