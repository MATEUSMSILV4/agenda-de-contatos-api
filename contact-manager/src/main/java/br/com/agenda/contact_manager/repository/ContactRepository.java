package br.com.agenda.contact_manager.repository;
import br.com.agenda.contact_manager.model.Contact;
import org.springframework.data.domain.Page;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Page;


import java.util.List;


public interface ContactRepository extends JpaRepository<Contact, Long>, JpaSpecificationExecutor<Contact> {




    // Buscar contatos pelo nome
    Page<Contact> findByNameContainingIgnoreCase(
            String name, Pageable pageable);

    // Buscar contatos pelo email
    Page<Contact> findByEmailContainingIgnoreCase(String email,Pageable pageable);

    // Buscar contatos pelo telefone1
    Page<Contact> findByPhone1Containing(String phone1,Pageable pageable );

    // Buscar contatos pelo telefone2
    Page<Contact> findByPhone2Containing(String phone2,Pageable pageable);

    Page<Contact>findByFavoritoTrue(Pageable pageable );

    List<Contact> findByFavoritoTrue();






    boolean existsByEmailIgnoreCase(String email);


    List<Contact> id(Long id);
}
