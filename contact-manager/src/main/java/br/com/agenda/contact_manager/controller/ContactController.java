package br.com.agenda.contact_manager.controller;
import br.com.agenda.contact_manager.model.Contact;
import br.com.agenda.contact_manager.repository.ContactRepository;
import br.com.agenda.contact_manager.service.ContactService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.time.LocalDateTime;

@RestController
@RequestMapping("/contatos")
public class ContactController {

    private final ContactService contactService;
    private final ContactRepository contactRepository;

    public ContactController(ContactService contactService, ContactRepository contactRepository) {
        this.contactService = contactService;
        this.contactRepository = contactRepository;
    }

    @PostMapping
    public ResponseEntity<Contact> cadastrar(@RequestBody Contact contato) {
        Contact novoContato = contactRepository.save(contato);
        return ResponseEntity.status(HttpStatus.CREATED).body(novoContato);
    }
    @GetMapping
    public ResponseEntity<List<Contact>> listarContatos() {
        List<Contact> contacts = contactService.listarTodosContatos();
        return ResponseEntity.ok(contacts);
    }


    @GetMapping("/{id}")
    public ResponseEntity<Contact> buscarPorId(@PathVariable Long id) {

        Contact contact = contactService.findById(id);

        return ResponseEntity.ok(contact);
    }

    @GetMapping("/buscar")
    public ResponseEntity<List<Contact>> buscarPorNome(@RequestParam String name){
        List<Contact> contatos = contactService.searchByName(name);
        return ResponseEntity.ok(contatos);
    }

    // Atualizar contato
    @PutMapping("/{id}")
    public ResponseEntity<Contact> atualizar(
            @PathVariable Long id,
            @RequestBody Contact dadosAtualizados) {

        Contact atualizado = contactService.atualizarContato(id, dadosAtualizados);

        return ResponseEntity.ok(atualizado);
    }

    // Delata contato
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> excluir(@PathVariable Long id) {

        contactService.excluir(id);

        return ResponseEntity.noContent().build();
    }
}
