package be.profacile.formafacile.domain.model;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/** Mapping du contrat UML : voir docs/sprint-2.md. */
@Entity
@Table(name = "demande_inscription")
public class DemandeInscription {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "nom", nullable = false, length = 80)
    private String nom;

    @Column(name = "prenom", nullable = false, length = 80)
    private String prenom;

    @Column(name = "email", nullable = false, length = 150)
    private String email;

    @Column(name = "telephone", nullable = true, length = 20)
    private String telephone;

    @Column(name = "entreprise", nullable = true, length = 150)
    private String entreprise;

    @Column(name = "nb_participants", nullable = false)
    private int nbParticipants;

    @Enumerated(EnumType.STRING)
    @Column(name = "format_souhaite", nullable = false, length = 20)
    private Format formatSouhaite;

    @Column(name = "periode_souhaitee", nullable = true, length = 100)
    private String periodeSouhaitee;

    @Column(name = "message", nullable = true, columnDefinition = "TEXT")
    private String message;

    @Column(name = "consentement_rgpd", nullable = false)
    private boolean consentementRgpd;

    @Column(name = "date_demande", nullable = false)
    private LocalDateTime dateDemande;

    @Enumerated(EnumType.STRING)
    @Column(name = "statut", nullable = false, length = 30)
    private StatutDemande statut;

    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    @JoinColumn(name = "formation_id", nullable = false)
    private Formation formation;

    @OneToMany(mappedBy = "demande", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<NoteInterne> notes = new ArrayList<>();

    public DemandeInscription() {
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNom() { return nom; }
    public void setNom(String nom) { this.nom = nom; }

    public String getPrenom() { return prenom; }
    public void setPrenom(String prenom) { this.prenom = prenom; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getTelephone() { return telephone; }
    public void setTelephone(String telephone) { this.telephone = telephone; }

    public String getEntreprise() { return entreprise; }
    public void setEntreprise(String entreprise) { this.entreprise = entreprise; }

    public int getNbParticipants() { return nbParticipants; }
    public void setNbParticipants(int nbParticipants) { this.nbParticipants = nbParticipants; }

    public Format getFormatSouhaite() { return formatSouhaite; }
    public void setFormatSouhaite(Format formatSouhaite) { this.formatSouhaite = formatSouhaite; }

    public String getPeriodeSouhaitee() { return periodeSouhaitee; }
    public void setPeriodeSouhaitee(String periodeSouhaitee) { this.periodeSouhaitee = periodeSouhaitee; }

    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }

    public boolean getConsentementRgpd() { return consentementRgpd; }
    public void setConsentementRgpd(boolean consentementRgpd) { this.consentementRgpd = consentementRgpd; }

    public LocalDateTime getDateDemande() { return dateDemande; }
    public void setDateDemande(LocalDateTime dateDemande) { this.dateDemande = dateDemande; }

    public StatutDemande getStatut() { return statut; }
    public void setStatut(StatutDemande statut) { this.statut = statut; }

    public Formation getFormation() { return formation; }
    public void setFormation(Formation formation) { this.formation = formation; }

    public List<NoteInterne> getNotes() { return notes; }
    public void setNotes(List<NoteInterne> notes) { this.notes = notes; }
}
