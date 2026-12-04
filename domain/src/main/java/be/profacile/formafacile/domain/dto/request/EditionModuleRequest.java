package be.profacile.formafacile.domain.dto.request;


/** DTO d’entrée partagé par le contrôleur REST et le service. */
public record EditionModuleRequest(Integer ordre, String titre, String description, Integer dureeHeures) {
}
