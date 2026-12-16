package br.com.agenda.contact_manager.controller;
import br.com.agenda.contact_manager.DTO.ContactRequest;
import br.com.agenda.contact_manager.DTO.ContactResponse;
import br.com.agenda.contact_manager.model.Contact;
import br.com.agenda.contact_manager.service.ContactService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.net.URI;
import br.com.agenda.contact_manager.DTO.ContactResponse;

import java.util.List;


@RestController
@RequestMapping("/contatos")
public class ContactController {

    private final ContactService contactService;

    public ContactController(ContactService contactService) {
        this.contactService = contactService;
    }

    @PostMapping
    public ResponseEntity<ContactResponse> cadastrar(@Valid @RequestBody ContactRequest request) {
        ContactResponse criado = contactService.salvar(request);
        return ResponseEntity.created(URI.create("/contatos/" + criado.id())).body(criado);
    }

    @GetMapping
    public List<ContactResponse> listarContatos() {
        return contactService.listarTodosContatos();
    }

    @GetMapping("/{id}")
    public ContactResponse buscarPorId(@PathVariable Long id) {
        return contactService.buscarPorId(id);
    }

    @GetMapping("/buscar")
    public Page<ContactResponse> buscarPorNome(@RequestParam String name, Pageable pageable) {
        return contactService.searchByName(name, pageable);
    }

    @PutMapping("/{id}")
    public ContactResponse atualizar(@PathVariable Long id,
                                     @Valid @RequestBody ContactRequest request) {   // @Valid que faltava
        return contactService.atualizarContato(id, request);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> excluir(@PathVariable Long id) {
        contactService.excluir(id);
        return ResponseEntity.noContent().build();
    }

    @PutMapping("/{id}/favorito")
    public ContactResponse favoritar(@PathVariable Long id) {
        return contactService.definirContatoComoFavorito(id, true);
    }

    @DeleteMapping("/{id}/favorito")
    public ContactResponse desfavoritar(@PathVariable Long id) {
        return contactService.definirContatoComoFavorito(id, false);
    }

    @GetMapping("/favoritos")
    public Page<ContactResponse> listarFavoritos(Pageable pageable) {
        return contactService.listarFavoritos(pageable);
    }
}



