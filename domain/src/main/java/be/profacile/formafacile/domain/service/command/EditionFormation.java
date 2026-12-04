package be.profacile.formafacile.domain.service.command;

import be.profacile.formafacile.domain.model.Format;
import be.profacile.formafacile.domain.model.Niveau;
import java.math.BigDecimal;

/** Données métier : le mapper REST construit cette commande après validation HTTP. */
public record EditionFormation(String titre, String slug, String descriptionCourte, String descriptionDetaillee, Niveau niveau, Integer dureeHeures, Format format, BigDecimal prixIndicatif, String prerequis, String objectifs, String publicCible, Long categorieId, Long formateurId) {
}
