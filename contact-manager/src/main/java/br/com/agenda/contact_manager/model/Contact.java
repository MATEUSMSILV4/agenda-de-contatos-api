
package br.com.agenda.contact_manager.model;

import jakarta.persistence.*;
import jakarta.persistence.Column;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;


import java.time.LocalDateTime;

@Entity
@Table(name = "contato")
public class Contact {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    @Column(name = "telefone1", nullable = false)
    @NotBlank private String phone1;

    @Column(name = "telefone2", nullable = true)
    private String phone2;

    @Column(nullable = true)
    @Email private String email;


    @Column(name = "nome")
    @NotBlank private String name;

    @Column(name = "criado_em", nullable = false, updatable = false)
    private LocalDateTime criadoEm;

    @PrePersist
    public void prePersist() {
        if (this.criadoEm == null) {
            this.criadoEm = LocalDateTime.now();
        }
    }

    @Column(name = "favorito", nullable = false)
    private boolean favorito = false;





    @Column(name = "editado_em")
    private LocalDateTime editadoEm;




    // ID
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    // Nome
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    // Telefone principal
    public String getPhone1() {
        return phone1;
    }

    public void setPhone1(String phone1) {
        this.phone1 = phone1;
    }

    // Telefone secundário
    public String getPhone2() {
        return phone2;
    }

    public void setPhone2(String phone2) {
        this.phone2 = phone2;
    }

    // Email
    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public LocalDateTime getCriadoEm() {
        return criadoEm;
    }

    public void setCriadoEm(LocalDateTime criadoEm) {
        this.criadoEm = criadoEm;
    }


    public LocalDateTime getEditadoEm() {return editadoEm; }

    public void setEditadoEm(LocalDateTime editadoEm) {
        this.editadoEm = editadoEm;
    }


    public boolean isFavorito(){
        return favorito;
    }

    public void setFavorito(boolean favorito) {
        this.favorito = favorito;
    }


}
