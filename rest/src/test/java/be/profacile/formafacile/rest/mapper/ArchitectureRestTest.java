package be.profacile.formafacile.rest.mapper;

import static org.junit.jupiter.api.Assertions.*;

import be.profacile.formafacile.rest.controller.AdministrateurController;
import be.profacile.formafacile.rest.controller.AuthentificationController;
import be.profacile.formafacile.rest.controller.CategorieController;
import be.profacile.formafacile.rest.controller.DemandeInscriptionController;
import be.profacile.formafacile.rest.controller.FormateurController;
import be.profacile.formafacile.rest.controller.FormationController;
import be.profacile.formafacile.rest.controller.MessageContactController;
import be.profacile.formafacile.rest.controller.ModuleController;
import be.profacile.formafacile.rest.controller.NoteInterneController;
import be.profacile.formafacile.rest.dto.response.AdministrateurResponse;
import be.profacile.formafacile.rest.dto.response.CategorieResponse;
import be.profacile.formafacile.rest.dto.response.DemandeInscriptionAccuseResponse;
import be.profacile.formafacile.rest.dto.response.DemandeInscriptionResponse;
import be.profacile.formafacile.rest.dto.response.FormateurResponse;
import be.profacile.formafacile.rest.dto.response.FormationResponse;
import be.profacile.formafacile.rest.dto.response.MessageContactAccuseResponse;
import be.profacile.formafacile.rest.dto.response.MessageContactResponse;
import be.profacile.formafacile.rest.dto.response.ModuleResponse;
import be.profacile.formafacile.rest.dto.response.NoteInterneResponse;

import jakarta.persistence.Entity;

import org.junit.jupiter.api.Test;

import java.nio.charset.StandardCharsets;

class ArchitectureRestTest {
    @Test
    void transportSansAccesDirectALaBase() throws Exception {
        for (Class<?> classe :
                new Class<?>[] {
                    CategorieController.class,
                    FormateurController.class,
                    FormationController.class,
                    ModuleController.class,
                    DemandeInscriptionController.class,
                    NoteInterneController.class,
                    MessageContactController.class,
                    AdministrateurController.class,
                    AuthentificationController.class,
                    AuthentificationMapper.class,
                    AdministrateurMapper.class,
                    CategorieMapper.class,
                    DemandeInscriptionMapper.class,
                    FormateurMapper.class,
                    FormationMapper.class,
                    MessageContactMapper.class,
                    ModuleMapper.class,
                    NoteInterneMapper.class
                }) {
            try (var source =
                    classe.getResourceAsStream(
                            "/" + classe.getName().replace('.', '/') + ".class")) {
                assertNotNull(source);
                String code = new String(source.readAllBytes(), StandardCharsets.ISO_8859_1);
                assertFalse(
                        code.contains("be/profacile/formafacile/domain/repository/"),
                        classe.getSimpleName());
                assertFalse(
                        code.contains("jakarta/persistence/EntityManager"), classe.getSimpleName());
            }
        }
    }

    @Test
    void reponsesSansEntitesNiSecrets() {
        for (Class<?> dto :
                new Class<?>[] {
                    AdministrateurResponse.class,
                    CategorieResponse.class,
                    DemandeInscriptionAccuseResponse.class,
                    DemandeInscriptionResponse.class,
                    FormateurResponse.class,
                    FormationResponse.class,
                    MessageContactAccuseResponse.class,
                    MessageContactResponse.class,
                    ModuleResponse.class,
                    NoteInterneResponse.class
                }) {
            assertTrue(dto.isRecord());
            for (var composant : dto.getRecordComponents()) {
                String nom = composant.getName().toLowerCase();
                for (String interdit :
                        new String[] {"motdepasse", "password", "cheminchiffre", "consignesacces"})
                    assertFalse(nom.contains(interdit), dto.getSimpleName() + "." + nom);
                assertFalse(composant.getType().isAnnotationPresent(Entity.class));
                assertFalse(
                        composant
                                .getGenericType()
                                .getTypeName()
                                .matches(".*<(?:.*domain.model.*)>.*"));
            }
        }
    }
}
