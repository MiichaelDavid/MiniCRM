package com.minicrm.api.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
public class Contato {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String tipo; // Ex: "Telefone", "LinkedIn"
    private String valor; // Ex: "(11) 99999-9999"

    // Muitos Contatos pertencem a um Cliente
    @ManyToOne
    @JoinColumn(name = "cliente_id")
    @JsonIgnore // Importante: Evita loop infinito no JSON ao listar contatos dentro de cliente
    private Cliente cliente;
}
