package be.profacile.formafacile;

import static org.junit.jupiter.api.Assertions.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import be.profacile.formafacile.domain.model.StatutDemande;
import be.profacile.formafacile.domain.repository.*;
import be.profacile.formafacile.local.JwtLocalConfiguration;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.security.oauth2.jose.jws.MacAlgorithm;
import org.springframework.security.oauth2.jwt.*;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.DynamicPropertyRegistry;
import org.springframework.test.context.DynamicPropertySource;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.request.MockHttpServletRequestBuilder;

import tools.jackson.databind.JsonNode;
import tools.jackson.databind.ObjectMapper;

import java.time.Instant;
import java.util.List;
import java.util.UUID;

/** Pas de transaction de test : chaque requête traverse les transactions réelles des services. */
@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("local")
class FormaFacileApiTest {
    private static final String PASSWORD = UUID.randomUUID().toString();

    @DynamicPropertySource
    static void properties(DynamicPropertyRegistry r) {
        r.add("formafacile.demo.password", () -> PASSWORD);
        r.add("spring.datasource.url", () -> "jdbc:h2:mem:forma-api;DB_CLOSE_DELAY=-1");
    }

    @Autowired MockMvc mvc;
    @Autowired JwtEncoder encoder;
    @Autowired JwtDecoder decoder;
    @Autowired AdministrateurRepository admins;
    @Autowired NoteInterneRepository notes;
    @Autowired DemandeInscriptionRepository demandes;
    @Autowired ModuleRepository modules;
    @Autowired FormationRepository formations;
    @Autowired CategorieRepository categories;
    @Autowired FormateurRepository formateurs;
    @Autowired MessageContactRepository contacts;
    private final ObjectMapper json = new ObjectMapper();
    String bearer, slug;
    long formationId, categorieId, formateurId;

    @BeforeEach
    void donnees() throws Exception {
        notes.deleteAll();
        demandes.deleteAll();
        modules.deleteAll();
        formations.deleteAll();
        categories.deleteAll();
        formateurs.deleteAll();
        contacts.deleteAll();
        var login =
                execute(
                        post("/api/auth/login"),
                        "{\"email\":\"admin@example.invalid\",\"motDePasse\":\"" + PASSWORD + "\"}",
                        false,
                        200);
        bearer = "Bearer " + login.get("accessToken").asString();
        categorieId =
                execute(post("/api/categories"), "{\"libelle\":\"Informatique\"}", true, 201)
                        .get("id")
                        .asLong();
        formateurId =
                execute(
                                post("/api/formateurs"),
                                "{\"nom\":\"Exemple\",\"prenom\":\"Fictif\",\"email\":\"prof@example.invalid\",\"bio\":\"Bio"
                                    + " fictive\"}",
                                true,
                                201)
                        .get("id")
                        .asLong();
        slug = "java-" + UUID.randomUUID();
        formationId =
                execute(post("/api/formations"), formationJson(slug), true, 201).get("id").asLong();
    }

    JsonNode execute(
            MockHttpServletRequestBuilder request, String payload, boolean admin, int status)
            throws Exception {
        if (payload != null) request.contentType(MediaType.APPLICATION_JSON).content(payload);
        if (admin) request.header("Authorization", bearer);
        var result = mvc.perform(request).andExpect(status().is(status)).andReturn().getResponse();
        return result.getContentAsString().isBlank()
                ? json.readTree("null")
                : json.readTree(result.getContentAsString());
    }

    String formationJson(String identifiant) {
        return """
        {"titre":"Formation Java","slug":"%s","descriptionCourte":"Initiation",
        "descriptionDetaillee":"Programme fictif","niveau":"DEBUTANT","dureeHeures":4,
        "format":"PRESENTIEL","prixIndicatif":100,"objectifs":"Apprendre","publicCible":"Etudiants",
        "categorieId":%d,"formateurId":%d}
        """
                .formatted(identifiant, categorieId, formateurId);
    }

    void publier() throws Exception {
        execute(
                post("/api/formations/" + formationId + "/modules"),
                "{\"ordre\":1,\"titre\":\"Module"
                    + " 1\",\"description\":\"Pratique\",\"dureeHeures\":4}",
                true,
                201);
        execute(post("/api/formations/" + formationId + "/publication"), null, true, 200);
    }

    String demandeJson() {
        return """
        {"nom":"Visiteur","prenom":"Fictif","email":"visiteur@example.invalid","nbParticipants":1,
        "formatSouhaite":"PRESENTIEL","consentementRgpd":true}
        """;
    }

    long demander() throws Exception {
        return execute(
                        post("/api/formations/" + formationId + "/demandes"),
                        demandeJson(),
                        false,
                        201)
                .get("id")
                .asLong();
    }

    @Test
    void loginBCryptEtClaimsReels() throws Exception {
        var a = admins.findByEmail("admin@example.invalid").orElseThrow();
        assertTrue(a.getMotDePasse().startsWith("$2"));
        assertNotEquals(PASSWORD, a.getMotDePasse());
        var jwt = decoder.decode(bearer.substring(7));
        assertEquals("admin@example.invalid", jwt.getSubject());
        assertEquals(JwtLocalConfiguration.ISSUER, jwt.getIssuer().toString());
        assertEquals(List.of(JwtLocalConfiguration.AUDIENCE), jwt.getAudience());
        assertEquals(900, jwt.getExpiresAt().getEpochSecond() - jwt.getIssuedAt().getEpochSecond());
        mvc.perform(
                        post("/api/auth/login")
                                .contentType(MediaType.APPLICATION_JSON)
                                .content(
                                        "{\"email\":\"admin@example.invalid\",\"motDePasse\":\""
                                                + PASSWORD
                                                + "\"}"))
                .andExpect(status().isOk())
                .andExpect(header().string("Cache-Control", "no-store"))
                .andExpect(jsonPath("$.tokenType").value("Bearer"));
        mvc.perform(get("/api/mon-compte").header("Authorization", bearer))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.motDePasse").doesNotExist());
    }

    @Test
    void identifiantsInvalidesSansEnumeration() throws Exception {
        var mauvais =
                execute(
                        post("/api/auth/login"),
                        "{\"email\":\"admin@example.invalid\",\"motDePasse\":\"incorrect\"}",
                        false,
                        401);
        var absent =
                execute(
                        post("/api/auth/login"),
                        "{\"email\":\"absent@example.invalid\",\"motDePasse\":\"incorrect\"}",
                        false,
                        401);
        assertEquals(mauvais.get("detail").asString(), absent.get("detail").asString());
        execute(post("/api/auth/login"), "{}", false, 400);
        execute(
                post("/api/auth/login"),
                "{\"email\":\"invalide\",\"motDePasse\":\"secret\"}",
                false,
                400);
    }

    @Test
    void cataloguePublicEtBrouillonsPrives() throws Exception {
        execute(get("/api/formations/" + slug), null, false, 404);
        assertTrue(execute(get("/api/formations"), null, false, 200).isEmpty());
        execute(get("/api/formations/" + formationId + "/modules"), null, false, 403);
        execute(get("/api/formations/" + formationId + "/modules"), null, true, 200);
        execute(get("/api/categories"), null, false, 200);
        mvc.perform(get("/api/formateurs"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].email").doesNotExist());
        publier();
        assertEquals(
                formationId,
                execute(get("/api/formations/" + slug), null, false, 200).get("id").asLong());
        assertEquals(1, execute(get("/api/formations"), null, false, 200).size());
        assertEquals(
                1,
                execute(get("/api/formations/" + formationId + "/modules"), null, false, 200)
                        .size());
    }

    @Test
    void publicationExigeProgrammeEtTransitionsValides() throws Exception {
        execute(post("/api/formations/" + formationId + "/publication"), null, true, 409);
        publier();
        execute(post("/api/formations/" + formationId + "/publication"), null, true, 409);
        execute(
                post("/api/formations/" + formationId + "/modules"),
                "{\"ordre\":1,\"titre\":\"Doublon\",\"description\":\"Test\",\"dureeHeures\":1}",
                true,
                409);
        execute(post("/api/formations/" + formationId + "/depublication"), null, true, 200);
        execute(get("/api/formations/" + slug), null, false, 404);
        execute(post("/api/formations/" + formationId + "/depublication"), null, true, 409);
        execute(post("/api/formations/" + formationId + "/publication"), null, true, 200);
    }

    @Test
    void patchNeRemplacePasLesChampsAbsents() throws Exception {
        var r =
                execute(
                        patch("/api/formations/" + formationId),
                        "{\"titre\":\"Titre modifie\"}",
                        true,
                        200);
        assertEquals(4, r.get("dureeHeures").asInt());
        assertEquals(slug, r.get("slug").asString());
        assertEquals(categorieId, r.get("categorieId").asLong());
        execute(
                patch("/api/formations/" + formationId),
                "{\"titre\":\"Autre titre\",\"dureeHeures\":0}",
                true,
                400);
        assertEquals("Titre modifie", formations.findById(formationId).orElseThrow().getTitre());
        execute(patch("/api/formations/" + formationId), "{}", true, 200);
        execute(patch("/api/formations/" + formationId), "{\"statut\":\"PUBLIEE\"}", true, 400);
    }

    @Test
    void parcoursDemandeJusquaClotureEtFiltre() throws Exception {
        publier();
        long id = demander();
        assertEquals(StatutDemande.NOUVELLE, demandes.findById(id).orElseThrow().getStatut());
        for (String etat :
                List.of("CONTACTEE", "EN_ATTENTE_CONFIRMATION", "CONFIRMEE", "CLOTUREE")) {
            var r =
                    execute(
                            patch("/api/demandes/" + id + "/statut"),
                            "{\"statut\":\"" + etat + "\"}",
                            true,
                            200);
            assertEquals(etat, r.get("statut").asString());
        }
        assertEquals(
                1,
                execute(get("/api/demandes").param("statut", "CLOTUREE"), null, true, 200).size());
        assertTrue(
                execute(get("/api/demandes").param("statut", "NOUVELLE"), null, true, 200)
                        .isEmpty());
        execute(
                patch("/api/demandes/" + id + "/statut"),
                "{\"statut\":\"ANNULEE\",\"motif\":\"Test\"}",
                true,
                409);
    }

    @Test
    void demandePubliqueRetourneSeulementUnAccuse() throws Exception {
        publier();
        mvc.perform(
                        post("/api/formations/" + formationId + "/demandes")
                                .contentType(MediaType.APPLICATION_JSON)
                                .content(demandeJson()))
                .andExpect(status().isCreated())
                .andExpect(header().exists("Location"))
                .andExpect(jsonPath("$.id").isNumber())
                .andExpect(jsonPath("$.dateDemande").exists())
                .andExpect(jsonPath("$.email").doesNotExist())
                .andExpect(jsonPath("$.statut").doesNotExist())
                .andExpect(jsonPath("$.notes").doesNotExist());
    }

    @Test
    void annulationAvecNoteAtomiqueEtNotesPrivees() throws Exception {
        publier();
        long id = demander();
        execute(patch("/api/demandes/" + id + "/statut"), "{\"statut\":\"CONFIRMEE\"}", true, 409);
        execute(patch("/api/demandes/" + id + "/statut"), "{\"statut\":\"ANNULEE\"}", true, 400);
        assertEquals(StatutDemande.NOUVELLE, demandes.findById(id).orElseThrow().getStatut());
        execute(
                patch("/api/demandes/" + id + "/statut"),
                "{\"statut\":\"ANNULEE\",\"motif\":\"Annulation fictive\"}",
                true,
                200);
        var liste = execute(get("/api/demandes/" + id + "/notes"), null, true, 200);
        assertEquals("Annulation fictive", liste.get(0).get("contenu").asString());
        execute(post("/api/demandes/" + id + "/notes"), "{\"contenu\":\"Note privee\"}", true, 201);
        execute(get("/api/demandes/" + id + "/notes"), null, false, 401);
        execute(post("/api/demandes/" + id + "/notes"), "{\"contenu\":\"\"}", true, 400);
        execute(post("/api/formations/" + formationId + "/depublication"), null, true, 200);
        assertTrue(demandes.existsById(id));
    }

    @Test
    void contactsPublicsEtTraitementAdministratifIdempotent() throws Exception {
        String payload =
                "{\"nom\":\"Visiteur\",\"email\":\"visiteur@example.invalid\",\"sujet\":\"Information\",\"message\":\"Message"
                    + " fictif\"}";
        var r = execute(post("/api/contacts"), payload, false, 201);
        assertEquals(2, r.size());
        long id = r.get("id").asLong();
        execute(get("/api/contacts"), null, false, 401);
        assertEquals(1, execute(get("/api/contacts"), null, true, 200).size());
        execute(post("/api/contacts/" + id + "/traitement"), null, true, 200);
        execute(post("/api/contacts/" + id + "/traitement"), null, true, 200);
        assertTrue(contacts.findById(id).orElseThrow().getTraite());
        assertTrue(execute(get("/api/contacts"), null, true, 200).isEmpty());
        execute(
                post("/api/contacts"),
                payload.replace("visiteur@example.invalid", "incorrect"),
                false,
                400);
    }

    @Test
    void erreurs400404409SansEcrituresPartielles() throws Exception {
        execute(post("/api/categories"), "{\"libelle\":\"Informatique\"}", true, 409);
        execute(post("/api/formations"), formationJson(slug), true, 409);
        execute(
                post("/api/formations"),
                formationJson("autre")
                        .replace("\"categorieId\":" + categorieId, "\"categorieId\":999999999"),
                true,
                404);
        assertEquals(1, formations.count());
        execute(post("/api/formations"), "{}", true, 400);
        execute(get("/api/formations/inconnue"), null, false, 404);
        execute(post("/api/formations/999999999/publication"), null, true, 404);
        execute(get("/api/formations/-1/modules"), null, false, 400);
        execute(get("/api/demandes").param("statut", "INCONNU"), null, true, 400);
        execute(post("/api/demandes/999999999/notes"), "{\"contenu\":\"Test\"}", true, 404);
    }

    @Test
    void demandesInvalidesOuFormationNonPubliee() throws Exception {
        execute(post("/api/formations/" + formationId + "/demandes"), demandeJson(), false, 409);
        publier();
        execute(
                post("/api/formations/" + formationId + "/demandes"),
                demandeJson().replace("true", "false"),
                false,
                400);
        execute(
                post("/api/formations/" + formationId + "/demandes"),
                demandeJson().replace("\"nbParticipants\":1", "\"nbParticipants\":6"),
                false,
                400);
        execute(post("/api/formations/" + formationId + "/demandes"), "{}", false, 400);
        assertEquals(0, demandes.count());
    }

    String jeton(String sujet, String audience, Instant expiration) {
        var claims =
                JwtClaimsSet.builder()
                        .issuer(JwtLocalConfiguration.ISSUER)
                        .subject(sujet)
                        .audience(List.of(audience))
                        .issuedAt(Instant.now().minusSeconds(600))
                        .expiresAt(expiration)
                        .build();
        return "Bearer "
                + encoder.encode(
                                JwtEncoderParameters.from(
                                        JwsHeader.with(MacAlgorithm.HS256).build(), claims))
                        .getTokenValue();
    }

    @Test
    void jetonsInvalidesEtCompteInconnuRefuses() throws Exception {
        for (String token :
                List.of(
                        "Bearer invalide",
                        jeton("admin@example.invalid", "autre", Instant.now().plusSeconds(120)),
                        jeton(
                                "admin@example.invalid",
                                JwtLocalConfiguration.AUDIENCE,
                                Instant.now().minusSeconds(300)))) {
            mvc.perform(get("/api/mon-compte").header("Authorization", token))
                    .andExpect(status().isUnauthorized());
        }
        String inconnu =
                jeton(
                        "absent@example.invalid",
                        JwtLocalConfiguration.AUDIENCE,
                        Instant.now().plusSeconds(120));
        mvc.perform(
                        post("/api/categories")
                                .header("Authorization", inconnu)
                                .contentType(MediaType.APPLICATION_JSON)
                                .content("{\"libelle\":\"Interdite\"}"))
                .andExpect(status().isForbidden());
        mvc.perform(get("/api/demandes").header("Authorization", inconnu))
                .andExpect(status().isForbidden());
        mvc.perform(get("/api/route-inexistante").header("Authorization", bearer))
                .andExpect(status().isNotFound());
    }

    @Test
    void routesAdministrativesToujoursProtegees() throws Exception {
        for (String path :
                List.of(
                        "/api/mon-compte",
                        "/api/demandes",
                        "/api/contacts",
                        "/api/demandes/1/notes")) execute(get(path), null, false, 401);
        for (String path :
                List.of(
                        "/api/categories",
                        "/api/formateurs",
                        "/api/formations",
                        "/api/formations/1/modules",
                        "/api/formations/1/publication",
                        "/api/formations/1/depublication",
                        "/api/demandes/1/notes",
                        "/api/contacts/1/traitement")) execute(post(path), "{}", false, 401);
        execute(patch("/api/formations/1"), "{}", false, 401);
        execute(patch("/api/demandes/1/statut"), "{}", false, 401);
    }
}
