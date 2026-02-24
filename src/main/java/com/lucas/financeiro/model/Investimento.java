package com.lucas.financeiro.model;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Investimento {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nome;

    private String tipo; // RENDA_FIXA, RENDA_VARIAVEL, CRIPTO, FUNDO

    private Double valorInvestido;

    private Double valorAtual;

    private Double rentabilidade; // percentual

    private LocalDate dataAplicacao;

    private String instituicao; // ex: "Nubank", "XP", "Binance"

    private String observacao;
}
