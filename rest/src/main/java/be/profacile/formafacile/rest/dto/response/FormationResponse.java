package be.profacile.formafacile.rest.dto.response;

import be.profacile.formafacile.domain.model.*;

import java.math.BigDecimal;
import java.time.*;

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
        Long formateurId) {}
