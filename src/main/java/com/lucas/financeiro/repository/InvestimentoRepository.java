package com.lucas.financeiro.repository;

import com.lucas.financeiro.model.Investimento;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import java.util.List;

public interface InvestimentoRepository extends JpaRepository<Investimento, Long> {

    List<Investimento> findByTipo(String tipo);

    @Query("SELECT COALESCE(SUM(i.valorInvestido), 0) FROM Investimento i")
    Double totalInvestido();

    @Query("SELECT COALESCE(SUM(i.valorAtual), 0) FROM Investimento i")
    Double totalAtual();
}
