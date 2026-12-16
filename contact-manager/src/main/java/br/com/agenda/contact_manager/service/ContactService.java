package br.com.agenda.contact_manager.service;

import br.com.agenda.contact_manager.exception.ContactNotFoundException;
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



    private  final ContactRepository contactRepository;
    public ContactService(ContactRepository contactRepository) {
        this.contactRepository = contactRepository;
    }


     // salva no banco de dados

    @Transactional
    public Contact salvar(Contact contact) {

        if (contact.getName() == null || contact.getName().isBlank()) {
            throw new ContactNotFoundException("O nome é obrigatório");
        }

        if (contact.getPhone1()== null || contact.getPhone1().isBlank()){
            throw new ContactNotFoundException("O telefone principal é obrigatório");
        }
        // Verificar email duplicado
        if (contact.getEmail() != null && !contact.getEmail().isBlank()) {

            if (contactRepository.existsByEmailIgnoreCase(contact.getEmail())) {
                throw new ContactNotFoundException("Este e-mail já está em uso.");
            }
        }
        return contactRepository.save(contact);

    }

    // Listar contatos

    @Transactional(readOnly = true)
    public List<Contact> listarTodosContatos(){
        return contactRepository.findAll();
    }

    // Busca por ID
    public Contact findById(Long id){
        return contactRepository.findById(id)
                .orElseThrow(()-> new ContactNotFoundException("Contato não encontrado com id: " + id));
    }

    // Excluir contato

    @Transactional
    public void excluir(Long id) {

        if (!contactRepository.existsById(id)) {
            throw new ContactNotFoundException(
                    "Contato não encontrado com ID: " + id
            );
        }

        contactRepository.deleteById(id);
    }

    // pesquisa contato por nome
    @Transactional
    public Page<Contact> searchByName(String name, Pageable pageable){
        if (name == null || name.isBlank()){
            return contactRepository.findAll(pageable);
        }
        return  contactRepository.findByNameContainingIgnoreCase(name.trim(), pageable);
    }

    // atualizar contato

    @Transactional
    public  Contact atualizarContato(Long id, Contact dadosAtualizado){
        Contact contatoExistente = contactRepository.findById(id)
                .orElseThrow(() -> new ContactNotFoundException("Contato não encontrado:" + id));


        contatoExistente.setName(dadosAtualizado.getName());
        contatoExistente.setPhone1(dadosAtualizado.getPhone1());
        contatoExistente.setPhone1(dadosAtualizado.getPhone1());
        contatoExistente.setPhone2(dadosAtualizado.getPhone2());
        contatoExistente.setEmail(dadosAtualizado.getEmail());
        contatoExistente.setEditadoEm(LocalDateTime.now());


        if (contatoExistente.getName() == null || contatoExistente.getName().isBlank()) {
            throw new ContactNotFoundException("O nome é obrigatório");
        }

        if (contatoExistente.getPhone1()== null || contatoExistente.getPhone1().isBlank()){
            throw new ContactNotFoundException("O telefone principal é obrigatório");
        }


        return contactRepository.save(contatoExistente);
    }

    // Marca contatos como favorito

    @Transactional
    public Contact definirContatoComoFavorito( Long id,boolean favorito){
        Contact contato   = contactRepository.findById(id)
                .orElseThrow(()-> new ContactNotFoundException("não encontrado " + id));

        contato.setFavorito(favorito);
        return contato;
    }

    @Transactional(readOnly = true)
    public Page<Contact> listarFavoritos(Pageable pageable) {
        return contactRepository.findByFavoritoTrue(pageable);
    }

}
