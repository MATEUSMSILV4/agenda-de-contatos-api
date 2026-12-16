package br.com.agenda.contact_manager.exception;

public class DuplicateEmailException extends RuntimeException {
    public DuplicateEmailException() {
        super("Este e-mail já está em uso.");
    }
}
