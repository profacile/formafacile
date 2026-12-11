package be.profacile.formafacile.domain.repository;

import be.profacile.formafacile.domain.model.Formation;
import be.profacile.formafacile.domain.model.StatutPublication;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface FormationRepository extends JpaRepository<Formation, Long> {
    List<Formation> findByStatut(StatutPublication value);

    @org.springframework.data.jpa.repository.Lock(
            jakarta.persistence.LockModeType.PESSIMISTIC_WRITE)
    @org.springframework.data.jpa.repository.Query("select x from Formation x where x.id = :id")
    java.util.Optional<Formation> findForModification(
            @org.springframework.data.repository.query.Param("id") Long id);

    java.util.Optional<Formation> findBySlugAndStatut(String slug, StatutPublication statut);

    boolean existsBySlug(String slug);

    boolean existsBySlugAndIdNot(String slug, Long id);
}
