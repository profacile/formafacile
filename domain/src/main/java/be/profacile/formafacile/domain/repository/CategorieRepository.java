package be.profacile.formafacile.domain.repository;

import be.profacile.formafacile.domain.model.Categorie;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface CategorieRepository extends JpaRepository<Categorie, Long> {
    Optional<Categorie> findByLibelleIgnoreCase(String value);
}
