package br.com.agenda.contact_manager.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

public class ContactNotFoundException extends RuntimeException{

    public ContactNotFoundException(String message) {
        super(message);
    }
}
