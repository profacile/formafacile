package be.profacile.formafacile.domain.repository;

import be.profacile.formafacile.domain.model.Formation;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import be.profacile.formafacile.domain.model.StatutPublication;

public interface FormationRepository extends JpaRepository<Formation, Long> {
    List<Formation> findByStatut(StatutPublication value);
}
