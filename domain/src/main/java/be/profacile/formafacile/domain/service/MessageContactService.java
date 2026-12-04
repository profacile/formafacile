package be.profacile.formafacile.domain.service;

import be.profacile.formafacile.domain.model.MessageContact;
import java.util.List;

/** Contrat métier. Voir docs/services-sprint-3.md et les scénarios UML. */
public interface MessageContactService {

    /** UC envoyer un contact / état non traité. */
    MessageContact creer(MessageContact donnees);

    /** UC boîte de réception administrative. */
    List<MessageContact> rechercherNonTraites(String emailAuthentifie);

    /** UC marquer traité / attribution au compte connecté. */
    MessageContact traiter(Long id, String emailAuthentifie);
}
