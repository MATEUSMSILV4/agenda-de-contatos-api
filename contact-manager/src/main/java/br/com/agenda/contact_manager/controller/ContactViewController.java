package br.com.agenda.contact_manager.controller;

import br.com.agenda.contact_manager.exception.ContactNotFoundException;
import br.com.agenda.contact_manager.model.Contact;
import br.com.agenda.contact_manager.service.ContactService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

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
            @RequestParam(defaultValue = "") String q, Pageable pageable,
            @RequestParam(defaultValue = "false") boolean favoritos,
            Model model) {

        Page<Contact> contatos;
        if (favoritos) {
            contatos = contactService.listarFavoritos(pageable);
        }
        else{
            contatos = contactService.searchByName(q, pageable);
        }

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
        model.addAttribute("contato", new Contact());
        model.addAttribute("modoEdicao", false);
        return "contatos/form";
    }

    @GetMapping("/web/contatos/{id}/editar")
    public String editar(
            @PathVariable Long id,
            Model model,
            RedirectAttributes redirectAttributes) {

        try {
            model.addAttribute("contato", contactService.findById(id));
            model.addAttribute("modoEdicao", true);
            return "contatos/form";
        } catch (ContactNotFoundException e) {
            redirectAttributes.addFlashAttribute("erro", e.getMessage());
            return "redirect:/web/contatos";
        }
    }

    @PostMapping("/web/contatos/novo")
    public String salvar(
            @Valid @ModelAttribute("contato") Contact contato,
            BindingResult result,
            Model model,
            RedirectAttributes redirectAttributes) {

        model.addAttribute("modoEdicao", false);

        if (result.hasErrors()) {
            return "contatos/form";
        }

        // O formulário não pode definir o ID nem cadastrar como favorito.
        contato.setId(null);
        contato.setFavorito(false);

        try {
            contactService.salvar(contato);
            redirectAttributes.addFlashAttribute(
                    "sucesso", "Contato cadastrado com sucesso!");
            return "redirect:/web/contatos";
        } catch (ContactNotFoundException e) {
            result.rejectValue("email", "contato.email.duplicado", e.getMessage());
            return "contatos/form";
        }
    }

    @PostMapping("/web/contatos/{id}/editar")
    public String atualizar(
            @PathVariable Long id,
            @Valid @ModelAttribute("contato") Contact dados,
            BindingResult result,
            Model model,
            RedirectAttributes redirectAttributes) {

        model.addAttribute("modoEdicao", true);

        if (result.hasErrors()) {
            return "contatos/form";
        }

        final Contact atual;
        try {
            atual = contactService.findById(id);
        } catch (ContactNotFoundException e) {
            redirectAttributes.addFlashAttribute("erro", e.getMessage());
            return "redirect:/web/contatos";
        }

        // Mantém o estado de favorito já armazenado, sem confiar no formulário.
        dados.setId(id);
        dados.setFavorito(atual.isFavorito());

        try {
            contactService.atualizarContato(id, dados);
            redirectAttributes.addFlashAttribute(
                    "sucesso", "Contato atualizado com sucesso!");
            return "redirect:/web/contatos";
        } catch (ContactNotFoundException e) {
            result.rejectValue("email", "contato.email.duplicado", e.getMessage());
            return "contatos/form";
        }
    }

    @PostMapping("/web/contatos/{id}/excluir")
    public String excluir(
            @PathVariable Long id,
            RedirectAttributes redirectAttributes) {

        try {
            contactService.excluir(id);
            redirectAttributes.addFlashAttribute(
                    "sucesso", "Contato excluído com sucesso!");
        } catch (ContactNotFoundException e) {
            redirectAttributes.addFlashAttribute("erro", e.getMessage());
        }

        return "redirect:/web/contatos";
    }

    @PostMapping("/web/contatos/{id}/favorito")
    public String favorito(
            @PathVariable Long id,
            @RequestParam boolean favorito,
            RedirectAttributes redirectAttributes) {

        try {
            contactService.definirContatoComoFavorito(id, favorito);
            redirectAttributes.addFlashAttribute(
                    "sucesso",
                    favorito
                            ? "Contato adicionado aos favoritos!"
                            : "Contato removido dos favoritos!");
        } catch (ContactNotFoundException e) {
            redirectAttributes.addFlashAttribute("erro", e.getMessage());
        }

        return "redirect:/web/contatos";
    }

    @GetMapping("/web/relatorios")
    public String relatorios() {
        return "relatorios";
    }
}
