# FormaFacile — API REST et démonstration locale

## Démarrer

Prérequis : Git, JDK 25 (`JAVA_HOME` défini), PowerShell 7 pour `-MaskInput`. Le wrapper fournit Maven.

```powershell
.\mvnw.cmd clean install
$env:FORMAFACILE_DEMO_PASSWORD = Read-Host 'Mot de passe local choisi par toi (12 a 72 octets)' -MaskInput
& "$env:JAVA_HOME\bin\java.exe" -jar bootstrap/target/formafacile-bootstrap-0.1.0-SNAPSHOT.jar --spring.profiles.active=local
```

Le profil `local` écoute sur `127.0.0.1:8080`, crée une base H2 éphémère et un administrateur fictif `admin@example.invalid`. Le mot de passe vient de la variable d'environnement et est stocké en BCrypt. Il n'existe aucun mot de passe par défaut dans Git. À l'arrêt, les données sont perdues. La clé JWT est aléatoire et reste en mémoire : les jetons d'un ancien démarrage ne sont plus valides.

Dans un second terminal, définir la même variable, puis se connecter sans afficher le jeton :

```powershell
$env:FORMAFACILE_DEMO_PASSWORD = Read-Host 'Le meme mot de passe local' -MaskInput
$body = @{email='admin@example.invalid'; motDePasse=$env:FORMAFACILE_DEMO_PASSWORD} | ConvertTo-Json
$connexion = Invoke-RestMethod -Uri http://localhost:8080/api/auth/login -Method Post -ContentType 'application/json' -Body $body
$headers = @{Authorization="Bearer $($connexion.accessToken)"}
Invoke-RestMethod -Uri http://localhost:8080/api/mon-compte -Headers $headers
Invoke-RestMethod -Uri http://localhost:8080/api/categories
```

La réponse du login contient `accessToken`, `tokenType: Bearer`, `expiresIn: 900`. Le JWT signé HS256 dure 15 minutes ; sa signature, son émetteur, son audience, son expiration et son subject sont vérifiés. Le subject est l'email du compte, relu par les services. Le login envoie `Cache-Control: no-store` et n'expose pas si un compte existe.

Sans profil `local`, le contrôleur de login, l'émetteur de jetons et le peuplement local sont absents. L'application conserve l'émetteur externe configuré par `JWT_ISSUER_URI`. Ce profil de démonstration n'ajoute pas d'authentification de production.

## Routes

| Route | Accès / comportement |
|---|---|
| POST /api/auth/login | Local uniquement |
| GET /api/mon-compte | Administrateur connecté, sans hash |
| GET /api/categories ; POST /api/categories | Lecture publique ; création admin |
| GET /api/formateurs ; POST /api/formateurs | Lecture publique sans email ; création admin |
| GET /api/formations ; GET /api/formations/{slug} | Publiées uniquement, brouillon ou dépubliée → 404 |
| POST /api/formations ; PATCH /api/formations/{id} | Administration ; création BROUILLON, PATCH conserve les champs absents |
| POST /api/formations/{id}/publication ; POST /api/formations/{id}/depublication | Administration ; programme requis avant publication |
| GET /api/formations/{id}/modules ; POST /api/formations/{id}/modules | Lecture publique si publiée (sinon admin) ; ajout admin |
| POST /api/formations/{id}/demandes | Public, formation publiée, consentement obligatoire ; accusé limité |
| GET /api/demandes?statut=NOUVELLE ; PATCH /api/demandes/{id}/statut | Administration |
| GET /api/demandes/{id}/notes ; POST /api/demandes/{id}/notes | Administration uniquement |
| POST /api/contacts ; GET /api/contacts ; POST /api/contacts/{id}/traitement | Création publique ; liste des non-traités et traitement admin |

Création : 201 + Location. Les Location de catégories/formateurs et formations désignent leur URI de ressource ; les lectures unitaires de catégories/formateurs ne sont pas dans le contrat. La Location d'une formation brouillon n'est lisible publiquement qu'après publication. Modules, demandes, notes et contacts utilisent leur URI de collection (les listes privées restent authentifiées).

Le corps de création d'une formation utilise `EditionFormationRequest` avec les champs requis par le service. Le même DTO sert au PATCH, où null/absent signifie inchangé. Les identifiants, statuts serveur et propriétaires ne sont pas acceptés comme champs libres ; le mapper ne copie que la saisie autorisée.

La demande suit `NOUVELLE → CONTACTEE → EN_ATTENTE_CONFIRMATION → CONFIRMEE → CLOTUREE`. Une annulation avant état terminal requiert un motif et crée une note interne dans la même transaction. Une dépublication conserve les demandes et leurs notes. Un contact déjà traité reste traité (action idempotente).

## Tests

```powershell
.\mvnw.cmd clean install
.\mvnw.cmd -pl bootstrap -am test '-Dtest=FormaFacileApiTest,LoginAbsentHorsLocalTest,SocleHttpTest' '-Dsurefire.failIfNoSpecifiedTests=false'
```

`FormaFacileApiTest` effectue de vrais logins locaux puis traverse contrôleurs, mappers, services et repositories par MockMvc, avec H2 et OSIV désactivé. Aucune transaction de test ne masque le chargement JPA ou les commits. Les cas couvrent publication, programme, PATCH, demandes, transitions, annulation historisée, notes, contacts, droits, refus 400/401/403/404/409 et confidentialité des réponses publiques. Les jetons expirés et de mauvaise audience sont refusés. `LoginAbsentHorsLocalTest` vérifie la séparation des profils.

Les tests existants de domaine et de mappers restent exécutés par défaut. Les tests d'architecture incluent les nouveaux services et contrôleurs. La base H2 de test ne remplace pas une validation sur une base durable avec migrations avant un déploiement.
