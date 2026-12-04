package be.profacile.formafacile.domain.repository;

import be.profacile.formafacile.domain.model.MessageContact;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MessageContactRepository extends JpaRepository<MessageContact, Long> {

    List<MessageContact> findByTraiteFalse();
}
