package be.profacile.formafacile.domain.repository;

import be.profacile.formafacile.domain.model.NoteInterne;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface NoteInterneRepository extends JpaRepository<NoteInterne, Long> {
    List<NoteInterne> findByDemandeIdOrderByDateCreationAsc(Long value);
}
