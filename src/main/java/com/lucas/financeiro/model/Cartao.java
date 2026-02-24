package com.lucas.financeiro.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Cartao {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nome; // ex: "Nubank", "Inter"

    private String bandeira; // VISA, MASTERCARD, ELO, etc.

    private String tipo; // CREDITO, DEBITO

    private String ultimos4Digitos;

    private Double limite;

    private Integer diaFechamento;

    private Integer diaVencimento;

    private Boolean ativo = true;
}
