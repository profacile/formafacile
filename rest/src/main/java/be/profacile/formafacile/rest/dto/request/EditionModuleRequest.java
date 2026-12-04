package be.profacile.formafacile.rest.dto.request;


/** DTO HTTP d’entrée ; le mapper REST ne copie que les champs autorisés. */
public record EditionModuleRequest(Integer ordre, String titre, String description, Integer dureeHeures) {
}
