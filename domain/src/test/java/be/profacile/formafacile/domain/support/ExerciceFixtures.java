package be.profacile.formafacile.domain.support;

import be.profacile.formafacile.domain.model.*;
import java.time.*;
import java.math.BigDecimal;
import java.util.*;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

/** Fixtures fictives et vérification des effets, sans implémenter les services. */
public final class ExerciceFixtures {
    private ExerciceFixtures() {
    }
    public static final String EMAIL="compte@example.invalid";
    public static <T> T id(T entity,long value) {
        try {
            Class<?> type=entity.getClass();
            while(type!=null){
                try{
                    var f=type.getDeclaredField("id");
                    f.setAccessible(true);
                    f.set(entity,value);
                    return entity;
                }
                catch(NoSuchFieldException e){
                    type=type.getSuperclass();
                }
            }
            throw new IllegalStateException("Identifiant absent");
        }
        catch(IllegalAccessException e){
            throw new IllegalStateException(e);
        }
    }
    public static <T> void echo(org.springframework.data.jpa.repository.JpaRepository<T,Long> repo) {
        when(repo.save(any())).thenAnswer(i->i.getArgument(0));
        when(repo.saveAndFlush(any())).thenAnswer(i->i.getArgument(0));
    }
    public static void sansEcriture(Object repo) {
        assertFalse(mockingDetails(repo).getInvocations().stream().anyMatch(i->i.getMethod().getName().startsWith("save")||i.getMethod().getName().startsWith("delete")),"Un refus ne doit pas écrire en base");
    }
    public static void avecEcriture(Object repo) {
        assertTrue(mockingDetails(repo).getInvocations().stream().anyMatch(i->i.getMethod().getName().startsWith("save")),"L’action doit être persistée");
    }
    public static Administrateur admin(){
        var a=id(new Administrateur(),10);
        a.setEmail(EMAIL);
        a.setNom("Admin fictif");
        a.setMotDePasse("hash-fictif");
        return a;
    }
    public static Formation formation(){
        var f=id(new Formation(),1);
        f.setTitre("Java");
        f.setSlug("java");
        f.setDescriptionCourte("Résumé");
        f.setDescriptionDetaillee("Contenu");
        f.setNiveau(Niveau.DEBUTANT);
        f.setDureeHeures(2);
        f.setFormat(Format.PRESENTIEL);
        f.setPrixIndicatif(BigDecimal.TEN);
        f.setObjectifs("Apprendre");
        f.setPublicCible("Étudiants");
        f.setStatut(StatutPublication.BROUILLON);
        f.setCategorie(new Categorie());
        f.setFormateur(new Formateur());
        return f;
    }
    public static DemandeInscription demande(){
        var d=id(new DemandeInscription(),1);
        d.setNom("Exemple");
        d.setPrenom("Visiteur");
        d.setEmail("visiteur@example.invalid");
        d.setNbParticipants(1);
        d.setFormatSouhaite(Format.PRESENTIEL);
        d.setConsentementRgpd(true);
        d.setStatut(StatutDemande.NOUVELLE);
        return d;
    }
}
