# Finalisation du sprint JPA — 4 décembre 2026

Tickets : PFD-63, PFD-64, PFD-65 et PFD-66.

Référentiels, catalogue, modules, demandes et notes internes complétés. Le lot Administrateur/MessageContact de David est conservé par fusion de sa branche.

Validation : `mvnw.cmd clean verify`, 19 tests réussis. Les tests existants sont conservés sans changement. Les tests couvrent sauvegarde/relecture Hibernate et recherches Spring Data, relations, compositions/orphelins et démarrage Spring.

La suite consiste à compléter les méthodes de `domain.service.impl`, puis les DTO, mappers et contrôleurs du module `rest` selon [le guide services](services-sprint-3.md). Les autorisations décrites dans les TODO doivent être réellement implémentées avant exposition des endpoints.
