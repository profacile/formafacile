package be.profacile.formafacile.rest.mapper;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import java.nio.charset.StandardCharsets;

class ArchitectureRestTest {
    @Test
    void transportSansAccesDirectALaBase() throws Exception {
        for (Class<?> classe :
                new Class<?>[] {
                    be.profacile.formafacile.rest.mapper.AdministrateurMapper.class,
                    be.profacile.formafacile.rest.mapper.CategorieMapper.class,
                    be.profacile.formafacile.rest.mapper.DemandeInscriptionMapper.class,
                    be.profacile.formafacile.rest.mapper.FormateurMapper.class,
                    be.profacile.formafacile.rest.mapper.FormationMapper.class,
                    be.profacile.formafacile.rest.mapper.MessageContactMapper.class,
                    be.profacile.formafacile.rest.mapper.ModuleMapper.class,
                    be.profacile.formafacile.rest.mapper.NoteInterneMapper.class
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
                    be.profacile.formafacile.rest.dto.response.AdministrateurResponse.class,
                    be.profacile.formafacile.rest.dto.response.CategorieResponse.class,
                    be.profacile.formafacile.rest.dto.response.DemandeInscriptionAccuseResponse
                            .class,
                    be.profacile.formafacile.rest.dto.response.DemandeInscriptionResponse.class,
                    be.profacile.formafacile.rest.dto.response.FormateurResponse.class,
                    be.profacile.formafacile.rest.dto.response.FormationResponse.class,
                    be.profacile.formafacile.rest.dto.response.MessageContactAccuseResponse.class,
                    be.profacile.formafacile.rest.dto.response.MessageContactResponse.class,
                    be.profacile.formafacile.rest.dto.response.ModuleResponse.class,
                    be.profacile.formafacile.rest.dto.response.NoteInterneResponse.class
                }) {
            assertTrue(dto.isRecord());
            for (var composant : dto.getRecordComponents()) {
                String nom = composant.getName().toLowerCase();
                for (String interdit :
                        new String[] {"motdepasse", "password", "cheminchiffre", "consignesacces"})
                    assertFalse(nom.contains(interdit), dto.getSimpleName() + "." + nom);
                assertFalse(
                        composant.getType().isAnnotationPresent(jakarta.persistence.Entity.class));
                assertFalse(
                        composant
                                .getGenericType()
                                .getTypeName()
                                .matches(".*<(?:.*domain.model.*)>.*"));
            }
        }
    }
}
