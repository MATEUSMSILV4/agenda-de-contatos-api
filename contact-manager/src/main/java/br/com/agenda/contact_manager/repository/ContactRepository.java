package br.com.agenda.contact_manager.repository;
import br.com.agenda.contact_manager.model.Contact;
import org.springframework.data.domain.Page;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Page;


import java.util.List;


public interface ContactRepository extends JpaRepository<Contact, Long>, JpaSpecificationExecutor<Contact> {




    Page<Contact> findByNameContainingIgnoreCase(String name, Pageable pageable);

    Page<Contact> findByFavoritoTrue(Pageable pageable);

    boolean existsByEmailIgnoreCase(String email);

    // Para a atualização: ignora o próprio contato
    boolean existsByEmailIgnoreCaseAndIdNot(String email, Long id);
}
