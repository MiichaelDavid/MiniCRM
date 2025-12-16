package com.minicrm.api.model;

import jakarta.persistence.*;
import lombok.Data;
import java.util.List;

@Data // Lombok gera Getters, Setters, ToString, etc.
@Entity
public class Cliente {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String nome;

    @Column(nullable = false, unique = true)
    private String email;

    // Um Cliente tem muitos Contatos
    // mappedBy refere-se ao atributo "cliente" na classe Contato
    // CascadeType.ALL: Se deletar o cliente, deleta os contatos
    @OneToMany(mappedBy = "cliente", cascade = CascadeType.ALL)
    private List<Contato> contatos;
}
