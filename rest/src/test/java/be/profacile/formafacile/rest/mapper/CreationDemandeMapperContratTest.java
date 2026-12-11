package be.profacile.formafacile.rest.mapper;

import static org.junit.jupiter.api.Assertions.*;

import be.profacile.formafacile.rest.dto.request.*;

import org.junit.jupiter.api.Test;

class DemandeInscriptionMapperContratTest {

    @Test
    void leMappingConserveLaSaisieSansCreerIdentiteNiDroits() {
        var request =
                new CreationDemandeRequest(
                        "Exemple",
                        "Exemple",
                        "visiteur@example.invalid",
                        "Exemple",
                        "Exemple",
                        2,
                        be.profacile.formafacile.domain.model.Format.values()[0],
                        "Exemple",
                        "Exemple",
                        true);
        var entity = new DemandeInscriptionMapper().toEntity(request);
        assertEquals(request.prenom(), entity.getPrenom());
        assertEquals(request.email(), entity.getEmail());
        assertEquals(request.telephone(), entity.getTelephone());
        assertEquals(request.entreprise(), entity.getEntreprise());
        assertEquals(request.nbParticipants(), entity.getNbParticipants());
        assertEquals(request.formatSouhaite(), entity.getFormatSouhaite());
        assertEquals(request.periodeSouhaitee(), entity.getPeriodeSouhaitee());
        assertEquals(request.message(), entity.getMessage());
        assertEquals(request.consentementRgpd(), entity.getConsentementRgpd());
        assertNull(entity.getId(), "L’identifiant appartient à la persistance, pas au JSON");
        assertEquals(request.nom(), entity.getNom());
        assertNull(entity.getStatut(), "statut est fixé ou chargé par le service");
        assertNull(entity.getDateDemande(), "dateDemande est fixé ou chargé par le service");
        assertNull(entity.getFormation(), "formation est fixé ou chargé par le service");
    }
}
