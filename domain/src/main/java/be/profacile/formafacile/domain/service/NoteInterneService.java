package be.profacile.formafacile.domain.service;

import be.profacile.formafacile.domain.model.NoteInterne;
import java.util.List;

/** Contrat métier. Voir docs/services-sprint-3.md et les scénarios UML. */
public interface NoteInterneService {

    /** UC suivi demande / note interne privée. */
    NoteInterne ajouter(Long demandeId, String contenu, String emailAuthentifie);

    /** Séquence de lecture des notes / alternative accès interdit. */
    List<NoteInterne> rechercher(Long demandeId, String emailAuthentifie);
}
