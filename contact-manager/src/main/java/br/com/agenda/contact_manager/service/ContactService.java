package br.com.agenda.contact_manager.service;

import br.com.agenda.contact_manager.DTO.ContactRequest;
import br.com.agenda.contact_manager.DTO.ContactResponse;
import br.com.agenda.contact_manager.exception.ContactNotFoundException;
import br.com.agenda.contact_manager.exception.DuplicateEmailException;
import br.com.agenda.contact_manager.repository.ContactRepository;
import org.springframework.data.domain.Page;

import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import br.com.agenda.contact_manager.model.Contact;



import java.time.LocalDateTime;
import java.util.List;



@Service
public class ContactService {

    private final ContactRepository contactRepository;

    public ContactService(ContactRepository contactRepository) {
        this.contactRepository = contactRepository;
    }

    @Transactional
    public ContactResponse salvar(ContactRequest request) {
        String email = normalizar(request.email());

        if (email != null && contactRepository.existsByEmailIgnoreCase(email)) {
            throw new DuplicateEmailException();
        }

        Contact contact = new Contact();   // id, favorito e criadoEm ficam por conta do sistema
        preencher(contact, request, email);
        return ContactResponse.from(contactRepository.save(contact));
    }

    @Transactional(readOnly = true)
    public List<ContactResponse> listarTodosContatos() {
        return contactRepository.findAll().stream().map(ContactResponse::from).toList();
    }

    @Transactional(readOnly = true)
    public ContactResponse buscarPorId(Long id) {
        return ContactResponse.from(buscarEntidade(id));
    }

    @Transactional(readOnly = true)
    public Page<ContactResponse> searchByName(String name, Pageable pageable) {
        Page<Contact> pagina = (name == null || name.isBlank())
                ? contactRepository.findAll(pageable)
                : contactRepository.findByNameContainingIgnoreCase(name.trim(), pageable);
        return pagina.map(ContactResponse::from);
    }

    @Transactional
    public ContactResponse atualizarContato(Long id, ContactRequest request) {
        Contact contact = buscarEntidade(id);
        String email = normalizar(request.email());


        if (email != null && contactRepository.existsByEmailIgnoreCaseAndIdNot(email, id)) {
            throw new DuplicateEmailException();
        }

        preencher(contact, request, email);
        contact.setEditadoEm(LocalDateTime.now());
        return ContactResponse.from(contactRepository.save(contact));
    }

    @Transactional
    public ContactResponse definirContatoComoFavorito(Long id, boolean favorito) {
        Contact contact = buscarEntidade(id);
        contact.setFavorito(favorito);
        return ContactResponse.from(contact);
    }

    @Transactional(readOnly = true)
    public Page<ContactResponse> listarFavoritos(Pageable pageable) {
        return contactRepository.findByFavoritoTrue(pageable).map(ContactResponse::from);
    }

    @Transactional
    public void excluir(Long id) {
        if (!contactRepository.existsById(id)) {
            throw new ContactNotFoundException("Contato não encontrado com id: " + id);
        }
        contactRepository.deleteById(id);
    }




    /**
     * Busca um contato pelo ID.
     * Caso não encontre, lança ContactNotFoundException.
     */

    private Contact buscarEntidade(Long id) {
        return contactRepository.findById(id)
                .orElseThrow(() -> new ContactNotFoundException("Contato não encontrado com id: " + id));
    }

    private void preencher(Contact contact, ContactRequest request, String email) {
        contact.setName(request.name().trim());
        contact.setPhone1(request.phone1().trim());
        contact.setPhone2(normalizar(request.phone2()));
        contact.setEmail(email);
    }


    /**
     * Preenche os dados da entidade Contact com as informações recebidas.
     * Normaliza os campos antes de atribuí-los.
     */
    private String normalizar(String valor) {
        return (valor == null || valor.isBlank()) ? null : valor.trim();
    }
}
