package be.profacile.formafacile.domain.service;

import be.profacile.formafacile.domain.model.MessageContact;
import java.util.List;
import be.profacile.formafacile.domain.dto.request.CreationContactRequest;

/** Contrat métier. Voir docs/services-sprint-3.md et les scénarios UML. */
public interface MessageContactService {

    /** UC envoyer un contact / état non traité. */
    MessageContact creer(CreationContactRequest request);

    /** UC boîte de réception administrative. */
    List<MessageContact> rechercherNonTraites(String emailAuthentifie);

    /** UC marquer traité / attribution au compte connecté. */
    MessageContact traiter(Long id, String emailAuthentifie);
}
