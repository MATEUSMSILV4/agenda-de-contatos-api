package br.com.agenda.contact_manager.DTO;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public record ContactRequest(

        @NotBlank(message = "O nome é obrigatório")
        String name,

        @NotBlank(message = "O telefone principal é obrigatório")
        String phone1,

        String phone2,

        @Email(message = "E-mail inválido")
        String email
) {
}
