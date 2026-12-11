package be.profacile.formafacile.rest.mapper;

import static org.junit.jupiter.api.Assertions.*;

import be.profacile.formafacile.rest.dto.request.*;

import jakarta.validation.*;

import org.junit.jupiter.api.*;

class ContratsDtoTest {
    static ValidatorFactory factory;
    static Validator validator;

    @BeforeAll
    static void validation() {
        factory = Validation.buildDefaultValidatorFactory();
        validator = factory.getValidator();
    }

    @AfterAll
    static void fermer() {
        factory.close();
    }

    @Test
    void emailEtChampsContactSontValidesAvantLeMapping() {
        var r = new CreationContactRequest("", "invalide", "", "");
        assertFalse(validator.validate(r).isEmpty());
        var bon =
                new CreationContactRequest(
                        "Test", "test@example.invalid", "Sujet", "Message fictif");
        assertTrue(validator.validate(bon).isEmpty());
        var entite = new MessageContactMapper().toEntity(bon);
        assertEquals("Message fictif", entite.getMessage());
        assertNull(entite.getId());
        assertNull(entite.getAdministrateur());
    }

    @Test
    void patchFormationSansChampsEstValideEtNeFixePasDeDuree() {
        var r =
                new EditionFormationRequest(
                        null, null, null, null, null, null, null, null, null, null, null, null,
                        null);
        assertTrue(validator.validate(r).isEmpty());
        assertEquals(0, new FormationMapper().toModifications(r).getDureeHeures());
    }
}
