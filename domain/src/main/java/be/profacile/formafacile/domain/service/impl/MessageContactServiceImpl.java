package be.profacile.formafacile.domain.service.impl;

import static be.profacile.formafacile.domain.service.impl.ReglesMetier.*;

import be.profacile.formafacile.domain.exception.*;
import be.profacile.formafacile.domain.model.*;
import be.profacile.formafacile.domain.model.MessageContact;
import be.profacile.formafacile.domain.repository.AdministrateurRepository;
import be.profacile.formafacile.domain.repository.MessageContactRepository;
import be.profacile.formafacile.domain.service.MessageContactService;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.*;
import java.util.*;
import java.util.List;

/** Service transactionnel des cas d’utilisation UML. */
@Service
@Transactional(readOnly = true)
public class MessageContactServiceImpl implements MessageContactService {
    private final MessageContactRepository messages;
    private final AdministrateurRepository administrateurs;

    public MessageContactServiceImpl(
            MessageContactRepository messages, AdministrateurRepository administrateurs) {
        this.messages = messages;
        this.administrateurs = administrateurs;
    }

    // UML : UC envoyer un contact / état non traité.
    @Override
    @Transactional
    public MessageContact creer(MessageContact donnees) {
        exiger(donnees != null, "Contact requis");
        MessageContact m = new MessageContact();
        m.setNom(texte(donnees.getNom(), 80));
        m.setEmail(emailValide(donnees.getEmail()));
        m.setSujet(texte(donnees.getSujet(), 150));
        m.setMessage(texte(donnees.getMessage(), Integer.MAX_VALUE));
        m.setDateEnvoi(LocalDateTime.now());
        m.setTraite(false);
        m.setAdministrateur(null);
        return messages.saveAndFlush(m);
    }

    // UML : UC boîte de réception administrative.
    @Override
    public List<MessageContact> rechercherNonTraites(String emailAuthentifie) {
        var admin =
                administrateurs
                        .findByEmail(identite(emailAuthentifie))
                        .orElseThrow(() -> new AccesInterditException("Administrateur requis"));
        return messages.findByTraiteFalse();
    }

    // UML : UC marquer traité / attribution au compte connecté.
    @Override
    @Transactional
    public MessageContact traiter(Long id, String emailAuthentifie) {
        var admin =
                administrateurs
                        .findByEmail(identite(emailAuthentifie))
                        .orElseThrow(() -> new AccesInterditException("Administrateur requis"));
        MessageContact m = reference(messages.findById(idValide(id)));
        if (m.getTraite()) return m;
        m.setTraite(true);
        m.setAdministrateur(admin);
        return messages.saveAndFlush(m);
    }
}
