package br.com.agenda.contact_manager.controller;
import br.com.agenda.contact_manager.model.Contact;
import br.com.agenda.contact_manager.service.ContactService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/contatos")
public class ContactController {

    private final ContactService contactService;



    public ContactController(ContactService contactService) {
        this.contactService = contactService;

    }

    @PostMapping
    public ResponseEntity<Contact> cadastrar(@Valid @RequestBody Contact contato) {
        Contact novoContato = contactService.salvar(contato);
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
    public ResponseEntity<Page<Contact>> buscarPorNome(@RequestParam String name, Pageable pageable) {
        Page<Contact> contatos = contactService.searchByName( name,pageable );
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

    // Rotas da função de favoritar contatos

    @PutMapping("/{id}/favorito")
    public ResponseEntity<Contact> favoritar(@PathVariable Long id) {
        return ResponseEntity.ok(contactService.definirContatoComoFavorito(id, true));
    }


    @DeleteMapping("/{id}/favorito")
    public ResponseEntity<Contact> desfavoritar(@PathVariable Long id) {
        return ResponseEntity.ok(contactService.definirContatoComoFavorito(id, false));
    }


    @GetMapping("/favoritos")
    public Page<Contact> listarFavoritos(Pageable pageable) {
        return contactService.listarFavoritos(pageable);
    }

}



