# FormaFacile — PROFACILE SRL

Backend pédagogique Java 25, Spring Boot et Maven Wrapper. Entités JPA, repositories, interfaces de services et implémentations transactionnelles sont corrigés. Les DTO et mappers HTTP sont dans `rest`, les services dans `domain`.

Lire [le guide services, routes et tests du sprint 3](docs/services-sprint-3.md) pour les règles métier, les contrôleurs restants, les prérequis et les limites. [Analyse JPA et UML du sprint 2](docs/sprint-2.md).

```text
domain/model             entités et énumérations JPA
domain/repository        interactions DB Spring Data
domain/service           interfaces métier
domain/service/impl      services transactionnels complets
rest/dto/request         entrées HTTP validées
rest/dto/response        sorties explicites sans entités JPA
rest/mapper              conversions DTO / entité
rest/controller          contrôleurs métier raccordés aux services
bootstrap                démarrage HTTP, JWT et adaptateurs techniques
```

## Vérifier

Installer JDK 25 et définir `JAVA_HOME`, puis :

```powershell
.\mvnw.cmd clean install
```

Tous les tests du socle et des services sont exécutés par défaut. Les anciens `*ExerciceTest` restent des contrats de régression actifs. Sous Linux/macOS : `sh mvnw clean install`.

## API et login local

Les contrôleurs sont raccordés aux services. Voir [le guide API et login local](docs/api-rest-local.md) pour démarrer, se connecter, tester et parcourir les routes. Les [requêtes HTTP](docs/api-rest-local.http) fournissent une recette complète sans jeton ni mot de passe committé.

## Continuer le sprint

Les contrôleurs et leur recette HTTP sont livrés. Compléter les parcours futurs en passant par les interfaces de services et les mappers. Ne pas injecter les repositories dans un contrôleur ou un mapper. Les règles et transitions sont déjà vérifiées dans les services. Le [guide](docs/services-sprint-3.md) donne les signatures et routes attendues.

Pour tester sur cet ordinateur, utiliser le profil `local` selon le guide. Hors de ce profil, configurer un émetteur JWT réel (`JWT_ISSUER_URI`) et la base. Les tests autonomes ne nécessitent aucune donnée ou clé réelle. La recette de déploiement et les intégrations externes restent distinctes des tests H2.

Branche de correction : `feature-profacile-PFD-82-api`, PR vers `develop` à relire avant fusion.

## Préproduction et exploitation

Voir [la configuration de production](docs/production.md) : PostgreSQL/Flyway, identité, secrets, santé, CORS, image et recette. Le mode local reste réservé aux données fictives.
