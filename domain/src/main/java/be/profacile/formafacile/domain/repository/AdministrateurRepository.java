package be.profacile.formafacile.domain.repository;

import be.profacile.formafacile.domain.model.Administrateur;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AdministrateurRepository extends JpaRepository<Administrateur, Long> {

    Optional<Administrateur> findByEmail(String value);
}
