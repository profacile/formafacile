package be.profacile.formafacile.domain.service;

import be.profacile.formafacile.domain.model.Formateur;
import java.util.List;
import be.profacile.formafacile.domain.dto.request.CreationFormateurRequest;

/** Contrat métier. Voir docs/services-sprint-3.md et les scénarios UML. */
public interface FormateurService {

    /** UC consulter les formateurs du catalogue. */
    List<Formateur> rechercher();

    /** UC administrer les formateurs / validation des données. */
    Formateur creer(CreationFormateurRequest request, String emailAuthentifie);
}
