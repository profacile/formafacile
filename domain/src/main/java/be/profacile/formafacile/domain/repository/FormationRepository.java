package be.profacile.formafacile.domain.repository;

import be.profacile.formafacile.domain.model.Formation;
import be.profacile.formafacile.domain.model.StatutPublication;
import jakarta.persistence.LockModeType;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface FormationRepository extends JpaRepository<Formation, Long> {
    List<Formation> findByStatut(StatutPublication value);

    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("select x from Formation x where x.id = :id")
    Optional<Formation> findForModification(@Param("id") Long id);

    Optional<Formation> findBySlugAndStatut(String slug, StatutPublication statut);

    boolean existsBySlug(String slug);

    boolean existsBySlugAndIdNot(String slug, Long id);
}
