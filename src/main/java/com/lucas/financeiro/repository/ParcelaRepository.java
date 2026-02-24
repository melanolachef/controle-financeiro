package com.lucas.financeiro.repository;

import com.lucas.financeiro.model.Parcela;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import java.util.List;

public interface ParcelaRepository extends JpaRepository<Parcela, Long> {

    List<Parcela> findByStatus(String status);

    List<Parcela> findByStatusOrderByDataInicioDesc(String status);

    @Query("SELECT COALESCE(SUM(p.valorParcela * (p.numeroParcelas - p.parcelaAtual + 1)), 0) FROM Parcela p WHERE p.status = 'ATIVA'")
    Double totalParcelasRestantes();
}
