package be.profacile.formafacile.domain.service.impl;

import static be.profacile.formafacile.domain.service.impl.ReglesMetier.*;

import be.profacile.formafacile.domain.exception.*;
import be.profacile.formafacile.domain.model.*;
import be.profacile.formafacile.domain.model.NoteInterne;
import be.profacile.formafacile.domain.repository.AdministrateurRepository;
import be.profacile.formafacile.domain.repository.DemandeInscriptionRepository;
import be.profacile.formafacile.domain.repository.NoteInterneRepository;
import be.profacile.formafacile.domain.service.NoteInterneService;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.*;
import java.util.*;
import java.util.List;

/** Service transactionnel des cas d’utilisation UML. */
@Service
@Transactional(readOnly = true)
public class NoteInterneServiceImpl implements NoteInterneService {
    private final NoteInterneRepository notes;
    private final DemandeInscriptionRepository demandes;
    private final AdministrateurRepository administrateurs;

    public NoteInterneServiceImpl(
            NoteInterneRepository notes,
            DemandeInscriptionRepository demandes,
            AdministrateurRepository administrateurs) {
        this.notes = notes;
        this.demandes = demandes;
        this.administrateurs = administrateurs;
    }

    // UML : UC suivi demande / note interne privée.
    @Override
    @Transactional
    public NoteInterne ajouter(Long demandeId, String contenu, String emailAuthentifie) {
        var admin =
                administrateurs
                        .findByEmail(identite(emailAuthentifie))
                        .orElseThrow(() -> new AccesInterditException("Administrateur requis"));
        var demande = reference(demandes.findById(idValide(demandeId)));
        NoteInterne n = new NoteInterne();
        n.setContenu(texte(contenu, Integer.MAX_VALUE));
        n.setAdministrateur(admin);
        n.setDemande(demande);
        n.setDateCreation(LocalDateTime.now());
        return notes.saveAndFlush(n);
    }

    // UML : Séquence de lecture des notes / alternative accès interdit.
    @Override
    public List<NoteInterne> rechercher(Long demandeId, String emailAuthentifie) {
        var admin =
                administrateurs
                        .findByEmail(identite(emailAuthentifie))
                        .orElseThrow(() -> new AccesInterditException("Administrateur requis"));
        reference(demandes.findById(idValide(demandeId)));
        return notes.findByDemandeIdOrderByDateCreationAsc(demandeId);
    }
}
