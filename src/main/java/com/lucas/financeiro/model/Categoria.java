package com.lucas.financeiro.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Categoria {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nome;

    private String icone; // bootstrap icon class, ex: "bi-cart"

    private String cor; // hex color, ex: "#ef4444"
}
