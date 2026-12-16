package br.com.agenda.contact_manager.controller;

import br.com.agenda.contact_manager.DTO.ContactRequest;
import br.com.agenda.contact_manager.DTO.ContactResponse;
import br.com.agenda.contact_manager.exception.ContactNotFoundException;
import br.com.agenda.contact_manager.exception.DuplicateEmailException;
import br.com.agenda.contact_manager.service.ContactService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class ContactViewController {

    private final ContactService contactService;

    public ContactViewController(ContactService contactService) {
        this.contactService = contactService;
    }

    @GetMapping("/")
    public String inicio() {
        return "redirect:/web/contatos";
    }

    @GetMapping("/web/contatos")
    public String listar(
            @RequestParam(defaultValue = "") String q,
            Pageable pageable,
            @RequestParam(defaultValue = "false") boolean favoritos,
            Model model) {

        Page<ContactResponse> contatos = favoritos
                ? contactService.listarFavoritos(pageable)
                : contactService.searchByName(q, pageable);

        model.addAttribute("contatos", contatos);
        model.addAttribute("q", q);
        model.addAttribute("favoritos", favoritos);

        model.addAttribute("total", contatos.getTotalElements());
        model.addAttribute("paginaAtual", contatos.getNumber());
        model.addAttribute("totalPaginas", contatos.getTotalPages());
        model.addAttribute("temAnterior", contatos.hasPrevious());
        model.addAttribute("temProxima", contatos.hasNext());
        model.addAttribute("tamanhoPagina", contatos.getSize());

        return "contatos/lista";
    }

    @GetMapping("/web/contatos/novo")
    public String novo(Model model) {
        model.addAttribute("contato", new ContactRequest(null, null, null, null));
        model.addAttribute("modoEdicao", false);
        return "contatos/form";
    }

    @GetMapping("/web/contatos/{id}/editar")
    public String editar(@PathVariable Long id, Model model, RedirectAttributes redirect) {
        try {
            model.addAttribute("contato", contactService.buscarPorId(id).toRequest());
            model.addAttribute("contatoId", id);
            model.addAttribute("modoEdicao", true);
            return "contatos/form";
        } catch (ContactNotFoundException e) {
            redirect.addFlashAttribute("erro", e.getMessage());
            return "redirect:/web/contatos";
        }
    }

    @PostMapping("/web/contatos/novo")
    public String salvar(@Valid @ModelAttribute("contato") ContactRequest contato,
                         BindingResult result, Model model, RedirectAttributes redirect) {

        model.addAttribute("modoEdicao", false);
        if (result.hasErrors()) {
            return "contatos/form";
        }

        try {
            contactService.salvar(contato);
            redirect.addFlashAttribute("sucesso", "Contato cadastrado com sucesso!");
            return "redirect:/web/contatos";
        } catch (DuplicateEmailException e) {
            result.rejectValue("email", "email.duplicado", e.getMessage());
            return "contatos/form";
        }
    }

    @PostMapping("/web/contatos/{id}/editar")
    public String atualizar(@PathVariable Long id,
                            @Valid @ModelAttribute("contato") ContactRequest contato,
                            BindingResult result, Model model, RedirectAttributes redirect) {

        model.addAttribute("modoEdicao", true);
        model.addAttribute("contatoId", id);
        if (result.hasErrors()) {
            return "contatos/form";
        }

        try {
            contactService.atualizarContato(id, contato);
            redirect.addFlashAttribute("sucesso", "Contato atualizado com sucesso!");
            return "redirect:/web/contatos";
        } catch (ContactNotFoundException e) {
            redirect.addFlashAttribute("erro", e.getMessage());
            return "redirect:/web/contatos";
        } catch (DuplicateEmailException e) {
            result.rejectValue("email", "email.duplicado", e.getMessage());
            return "contatos/form";
        }
    }

    @PostMapping("/web/contatos/{id}/excluir")
    public String excluir(@PathVariable Long id, RedirectAttributes redirect) {
        try {
            contactService.excluir(id);
            redirect.addFlashAttribute("sucesso", "Contato excluído com sucesso!");
        } catch (ContactNotFoundException e) {
            redirect.addFlashAttribute("erro", e.getMessage());
        }
        return "redirect:/web/contatos";
    }

    @PostMapping("/web/contatos/{id}/favorito")
    public String favorito(@PathVariable Long id,
                           @RequestParam boolean favorito,
                           RedirectAttributes redirect) {
        try {
            contactService.definirContatoComoFavorito(id, favorito);
            redirect.addFlashAttribute("sucesso",
                    favorito ? "Contato adicionado aos favoritos!"
                            : "Contato removido dos favoritos!");
        } catch (ContactNotFoundException e) {
            redirect.addFlashAttribute("erro", e.getMessage());
        }
        return "redirect:/web/contatos";
    }

    @GetMapping("/web/relatorios")
    public String relatorios() {
        return "relatorios";
    }
}