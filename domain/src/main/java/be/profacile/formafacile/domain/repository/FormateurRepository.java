package be.profacile.formafacile.domain.repository;

import be.profacile.formafacile.domain.model.Formateur;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface FormateurRepository extends JpaRepository<Formateur, Long> {
    Optional<Formateur> findByEmail(String value);
}
