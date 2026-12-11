# FormaFacile — Services corrigés et contrôleurs du sprint 3

## Parcours retenu

`JSON → @Valid Request DTO → Mapper REST → interface Service → ServiceImpl → Repository → base`

Retour : `entité chargée/sauvegardée → Mapper REST → Response DTO → JSON`.

Les entités, repositories et services appartiennent à **domain**. Les DTO, mappers, contrôleurs et erreurs HTTP appartiennent à **rest**. Le câblage Spring Boot, la sécurité JWT et les adaptateurs techniques sont dans **bootstrap**. Aucun DTO/command HTTP dans le domaine. Aucun EntityManager dans les services. Chaque implémentation reçoit ses repositories privés/final par constructeur.

Le mapper copie uniquement les champs de saisie autorisés. Les identifiants de relations sont passés séparément au service, qui charge les vraies références, contrôle l’acteur et fixe états/dates serveur. Il ne fait jamais un `save` aveugle de l’objet du JSON. Le contrôleur injecte une **interface** de service et le mapper, jamais un repository. Pour les actions simples (statut, note, code postal), il transmet des scalaires validés au service.

## Travail livré et travail à faire

Tous les contrats actuels de services sont implémentés. Les contrôleurs déjà présents sont conservés. Les dépendances HTTP/validation, la traduction des exceptions en 400/403/404/409 et le resource server JWT sont câblés. Le travail de développement restant du sprint consiste à brancher les **contrôleurs métier manquants**, puis écrire leurs tests HTTP avec succès, validation, absence de jeton, mauvais acteur et transitions interdites. Aucun contrôleur factice ne renvoie un succès artificiel.

Les routes ci-dessous sont le contrat proposé pour les contrôleurs **à écrire** ; elles ne sont pas toutes disponibles dès maintenant.

| Route | Service appelé | Acteur / réponse |
|---|---|---|
| GET /api/categories ; POST /api/categories | CategorieService.rechercher / creer | Public / administrateur |
| GET /api/formateurs ; POST /api/formateurs | FormateurService.rechercher / creer | Public (sans email) / administrateur |
| GET /api/formations ; GET /api/formations/{slug} | FormationService.rechercherPubliees / consulterPubliee | Public, publiées seulement |
| POST /api/formations ; PATCH /api/formations/{id} | FormationService.creer / modifier | Administrateur |
| POST /api/formations/{id}/publication ; POST /api/formations/{id}/depublication | FormationService.publier / depublier | Administrateur |
| GET /api/formations/{id}/modules ; POST /api/formations/{id}/modules | ModuleService.rechercherPourFormation / ajouter | Public si publiée / administrateur |
| POST /api/formations/{id}/demandes | DemandeInscriptionService.creer | Public, retourner toAccuse |
| GET /api/demandes ; PATCH /api/demandes/{id}/statut | DemandeInscriptionService.rechercher / changerStatut | Administrateur |
| GET /api/demandes/{id}/notes ; POST /api/demandes/{id}/notes | NoteInterneService.rechercher / ajouter | Administrateur uniquement |
| POST /api/contacts ; GET /api/contacts ; POST /api/contacts/{id}/traitement | MessageContactService.creer / rechercher / traiter | Création publique avec toAccuse ; lecture/traitement admin |

## Règles et limites du parcours

Le programme doit être présent, avec des ordres continus à partir de 1, avant publication. Les brouillons et notes internes restent privés. Les demandes suivent NOUVELLE → CONTACTEE → EN_ATTENTE_CONFIRMATION → CONFIRMEE → CLOTUREE ; une annulation préterminale exige un motif et crée une note interne dans la même transaction. Une dépublication conserve les demandes. Les formulaires publics retournent `mapper.toAccuse(...)`, les réponses complètes sont réservées à l’administration.

## Entrées et mappers

| DTO d’entrée | Mapper de ressource |
|---|---|
| `CreationDemandeRequest` | `DemandeInscriptionMapper` |
| `CreationFormateurRequest` | `FormateurMapper` |
| `EditionFormationRequest` | `FormationMapper` |
| `CreationContactRequest` | `MessageContactMapper` |
| `EditionModuleRequest` | `ModuleMapper` |

Les Response DTO sont dans `rest.dto.response`, avec des champs scalaires et des identifiants de relations. Aucune entité JPA ni hash ne doit être sérialisé par un contrôleur. Les mappers ne chargent pas eux-mêmes les relations ; les requêtes des services chargent les collections nécessaires. Ne pas réactiver Open Session in View pour contourner un chargement manquant.

Pour PATCH, null signifie **inchangé**. Formation et Adresse ont des primitives JPA : utiliser `toModifications(request)` puis passer les wrappers facultatifs séparément à la signature du service (`dureeHeures`, ou `surfaceM2`, `nbPieces`, `animaux`). Leurs valeurs absentes ne doivent pas devenir 0/false. Les identifiants, rôles, mots de passe et propriétaires ne font pas partie des modifications publiques.

## Écrire un contrôleur

1. Déclarer `@RestController` et `@RequestMapping`, injecter le service par son interface et son mapper par constructeur.
2. Pour une entrée JSON : `@Valid @RequestBody XxxRequest request`. Valider aussi les listes imbriquées (`@Valid`) et paramètres (`@Positive`, bornes de pagination).
3. Prendre l’email depuis le principal JWT (`Authentication.getName()`, subject configuré comme email), jamais depuis un champ JSON d’acteur. Les services relisent le type du compte en base.
4. Appeler `mapper.toEntity(request)` ou `toModifications(request)`, puis le service avec les identifiants séparés. Exemple conceptuel : `service.creer(mapper.toEntity(request), request.relationId(), authentication.getName())` ; adapter à la signature exacte ci-dessous.
5. Mapper le résultat en Response DTO. Répondre 201 + Location pour une création, 200 pour une lecture/modification/action. Les exceptions métier sont traduites par `ApiExceptionHandler` ; ne pas les avaler dans chaque contrôleur.
6. Ajouter les tests HTTP : entrée invalide → 400, anonyme privé → 401, acteur interdit → 403, absent → 404, conflit → 409, résultat sans entités/secret. Tester aussi le contenu réellement persisté.

## Vérification

Prérequis : Git, JDK 25, `JAVA_HOME` défini, réseau disponible pour la première résolution Maven. Le wrapper fournit Maven.

```powershell
git switch develop
git pull --ff-only origin develop
# Après fusion de cette PR uniquement ; avant, inspecter la branche profacile-correction.
.\mvnw.cmd clean install
.\mvnw.cmd -pl domain test
.\mvnw.cmd -pl rest -am test '-Dtest=*Mapper*Test,ContratsDtoTest,ArchitectureRestTest' '-Dsurefire.failIfNoSpecifiedTests=false'
.\mvnw.cmd -pl bootstrap -am test '-Dtest=ServicesParcoursTest' '-Dsurefire.failIfNoSpecifiedTests=false'
```

Sous Linux/macOS, remplacer `.\mvnw.cmd` par `sh mvnw`. Les options `-D` avec points sont citées pour PowerShell. Les tests de services portent encore certains noms `*ExerciceTest` pour garder la continuité avec les contrats étudiants ; **ils s’exécutent désormais tous par défaut**. Aucun profil n’est nécessaire pour les activer ; `-Pexercices-services` reste compatible.

Les tests utilisent H2 et des données fictives ; cela ne remplace pas une recette sur la base de déploiement. Les tests d’architecture empêchent les accès à la DB depuis les mappers/contrôleurs, les dépendances REST du domaine et les services sans interface. Les nouveaux parcours testent la persistance, les droits et les refus, pas seulement la compilation.

## Lancer l’application hors des tests

Configurer `JWT_ISSUER_URI` vers un émetteur JWT réel accessible (signature, issuer et expiration vérifiés). Le subject du jeton correspond à l’email du compte existant en base. Aucun endpoint de login ni fausse clé de production n’est inventé ici. Les tests ont leur propre configuration, sans connexion à un émetteur réel.

La base H2 par défaut est une démonstration **éphémère** (`create-drop`). Aucun compte de production ou médical réel ne doit y être saisi. Pour une utilisation durable, configurer la base et des migrations avant le déploiement. Le serveur HTTP démarre ; les routes métier ne seront disponibles qu’après ajout de leurs contrôleurs.

## Signatures métier à appeler

### AdministrateurService

```java
Administrateur consulterCompteConnecte(String emailAuthentifie);
```

### CategorieService

```java
Categorie creer(String libelle, String emailAuthentifie);
```

### DemandeInscriptionService

```java
DemandeInscription creer(Long formationId, DemandeInscription donnees);
List<DemandeInscription> rechercher(StatutDemande statut, String emailAuthentifie);
DemandeInscription changerStatut(Long id, StatutDemande cible, String motif, String emailAuthentifie);
```

### FormateurService

```java
Formateur creer(Formateur donnees, String emailAuthentifie);
```

### FormationService

```java
Formation consulterPubliee(String slug);
Formation creer(Formation donnees, Long categorieId, Long formateurId, String emailAuthentifie);
Formation modifier(Long id, Formation donnees, Integer dureeHeures, Long categorieId, Long formateurId, String emailAuthentifie);
Formation publier(Long id, String emailAuthentifie);
Formation depublier(Long id, String emailAuthentifie);
```

### MessageContactService

```java
MessageContact creer(MessageContact donnees);
List<MessageContact> rechercherNonTraites(String emailAuthentifie);
MessageContact traiter(Long id, String emailAuthentifie);
```

### ModuleService

```java
List<Module> rechercherPourFormation(Long formationId, String emailAuthentifie);
Module ajouter(Long formationId, Module donnees, String emailAuthentifie);
```

### NoteInterneService

```java
NoteInterne ajouter(Long demandeId, String contenu, String emailAuthentifie);
List<NoteInterne> rechercher(Long demandeId, String emailAuthentifie);
```
