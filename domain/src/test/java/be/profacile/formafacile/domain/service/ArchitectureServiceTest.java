package be.profacile.formafacile.domain.service;

import static org.junit.jupiter.api.Assertions.*;

import be.profacile.formafacile.domain.service.impl.*;

import org.junit.jupiter.api.Test;

import java.lang.reflect.Modifier;
import java.nio.charset.StandardCharsets;
import java.util.Map;

class ArchitectureServiceTest {
    private static final Map<Class<?>, Class<?>> SERVICES =
            Map.ofEntries(
                    Map.entry(AuthentificationService.class, AuthentificationServiceImpl.class),
                    Map.entry(
                            InitialisationLocaleService.class,
                            InitialisationLocaleServiceImpl.class),
                    Map.entry(AdministrateurService.class, AdministrateurServiceImpl.class),
                    Map.entry(CategorieService.class, CategorieServiceImpl.class),
                    Map.entry(DemandeInscriptionService.class, DemandeInscriptionServiceImpl.class),
                    Map.entry(FormateurService.class, FormateurServiceImpl.class),
                    Map.entry(FormationService.class, FormationServiceImpl.class),
                    Map.entry(MessageContactService.class, MessageContactServiceImpl.class),
                    Map.entry(ModuleService.class, ModuleServiceImpl.class),
                    Map.entry(NoteInterneService.class, NoteInterneServiceImpl.class));

    @Test
    void interfacesEtImplementationsDistinctes() {
        SERVICES.forEach(
                (contrat, impl) -> {
                    assertTrue(contrat.isInterface());
                    assertTrue(contrat.isAssignableFrom(impl));
                    assertEquals(contrat.getSimpleName() + "Impl", impl.getSimpleName());
                    assertEquals(
                            "be.profacile.formafacile.domain.service.impl", impl.getPackageName());
                });
    }

    @Test
    void servicesIndependantsDuTransportEtDeEntityManager() throws Exception {
        for (Class<?> impl : SERVICES.values()) {
            try (var source =
                    impl.getResourceAsStream("/" + impl.getName().replace('.', '/') + ".class")) {
                assertNotNull(source);
                String code = new String(source.readAllBytes(), StandardCharsets.ISO_8859_1);
                for (String interdit :
                        new String[] {
                            "jakarta/persistence/EntityManager",
                            "jakarta/persistence/PersistenceContext",
                            "be/profacile/formafacile/rest/",
                            "org/springframework/web/",
                            "UnsupportedOperationException"
                        })
                    assertFalse(code.contains(interdit), impl.getSimpleName() + " : " + interdit);
            }
            for (var champ : impl.getDeclaredFields())
                if (champ.getType().getSimpleName().endsWith("Repository")) {
                    assertTrue(Modifier.isPrivate(champ.getModifiers()));
                    assertTrue(Modifier.isFinal(champ.getModifiers()));
                }
        }
    }
}
