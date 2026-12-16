package br.com.agenda.contact_manager.DTO;

import br.com.agenda.contact_manager.model.Contact;
import java.time.LocalDateTime;

public record ContactResponse(
        Long id,
        String name,
        String phone1,
        String phone2,
        String email,
        boolean favorito,
        LocalDateTime criadoEm,
        LocalDateTime editadoEm
) {
    public static ContactResponse from(Contact c) {
        return new ContactResponse(
                c.getId(), c.getName(), c.getPhone1(), c.getPhone2(),
                c.getEmail(), c.isFavorito(), c.getCriadoEm(), c.getEditadoEm());
    }

    public ContactRequest toRequest() {
        return new ContactRequest(name, phone1, phone2, email);
    }
}