package be.profacile.formafacile.domain.repository;

import be.profacile.formafacile.domain.model.Module;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ModuleRepository extends JpaRepository<Module, Long> {
    List<Module> findByFormationIdOrderByOrdreAsc(Long value);

    boolean existsByFormationIdAndOrdre(Long formationId, int ordre);
}
