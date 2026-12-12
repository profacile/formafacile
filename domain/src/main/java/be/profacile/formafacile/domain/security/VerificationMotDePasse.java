package be.profacile.formafacile.domain.security;

public interface VerificationMotDePasse {
    boolean verifier(String saisie, String hash);
}
