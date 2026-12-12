package be.profacile.formafacile.rest.dto.response;

public record ConnexionResponse(
        String accessToken,
        String tokenType,
        long expiresIn
) {
    @Override
    public String toString() {
        return "ConnexionResponse[confidentiel]";
    }
}
