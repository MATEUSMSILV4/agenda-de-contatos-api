package br.com.agenda.contact_manager.repository;
import br.com.agenda.contact_manager.model.Contact;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface ContactRepository extends JpaRepository<Contact, Long> {

    // Buscar contatos pelo nome
    List<Contact> findByNameContainingIgnoreCase(String name);

    // Buscar contatos pelo email
    List<Contact> findByEmailContainingIgnoreCase(String email);

    // Buscar contatos pelo telefone1
    List<Contact> findByPhone1Containing(String phone1);

    // Buscar contatos pelo telefone2
    List<Contact> findByPhone2Containing(String phone2);


    boolean existsByEmailIgnoreCase(String email);



}
