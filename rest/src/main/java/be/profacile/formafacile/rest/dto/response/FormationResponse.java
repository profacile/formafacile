package be.profacile.formafacile.rest.dto.response;

import be.profacile.formafacile.domain.model.Format;
import be.profacile.formafacile.domain.model.Niveau;
import be.profacile.formafacile.domain.model.StatutPublication;
import java.math.BigDecimal;

/** Contrat de sortie explicite : aucune entité JPA ni donnée d’authentification. */
public record FormationResponse(
        Long id,
        String titre,
        String slug,
        String descriptionCourte,
        String descriptionDetaillee,
        Niveau niveau,
        int dureeHeures,
        Format format,
        BigDecimal prixIndicatif,
        String prerequis,
        String objectifs,
        String publicCible,
        StatutPublication statut,
        Long categorieId,
        Long formateurId
) {}
