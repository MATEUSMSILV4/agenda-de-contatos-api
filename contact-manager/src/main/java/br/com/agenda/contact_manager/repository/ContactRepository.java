package br.com.agenda.contact_manager.repository;
import br.com.agenda.contact_manager.model.Contact;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

import java.awt.print.Pageable;
import java.util.List;


public interface ContactRepository extends JpaRepository<Contact, Long>, JpaSpecificationExecutor<Contact> {


    // Buscar contatos pelo nome
    List<Contact> findByNameContainingIgnoreCase(String name);

    // Buscar contatos pelo email
    List<Contact> findByEmailContainingIgnoreCase(String email);

    // Buscar contatos pelo telefone1
    List<Contact> findByPhone1Containing(String phone1);

    // Buscar contatos pelo telefone2
    List<Contact> findByPhone2Containing(String phone2);

    List<Contact>findByFavoritoTrue(Pageable pageable );

    List<Contact> findByFavoritoTrue();




    boolean existsByEmailIgnoreCase(String email);


    List<Contact> id(Long id);
}
