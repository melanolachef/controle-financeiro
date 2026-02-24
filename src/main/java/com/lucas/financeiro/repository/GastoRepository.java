package com.lucas.financeiro.repository;

import com.lucas.financeiro.model.Gasto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.time.LocalDate;
import java.util.List;

public interface GastoRepository extends JpaRepository<Gasto, Long> {

    List<Gasto> findByDataBetweenOrderByDataDesc(LocalDate inicio, LocalDate fim);

    List<Gasto> findTop10ByOrderByDataDesc();

    @Query("SELECT COALESCE(SUM(g.valor), 0) FROM Gasto g WHERE g.data BETWEEN :inicio AND :fim")
    Double somaGastosPeriodo(@Param("inicio") LocalDate inicio, @Param("fim") LocalDate fim);

    @Query("SELECT g.categoria.nome, SUM(g.valor) FROM Gasto g WHERE g.data BETWEEN :inicio AND :fim GROUP BY g.categoria.nome ORDER BY SUM(g.valor) DESC")
    List<Object[]> gastosPorCategoria(@Param("inicio") LocalDate inicio, @Param("fim") LocalDate fim);

    @Query("SELECT MONTH(g.data), SUM(g.valor) FROM Gasto g WHERE YEAR(g.data) = :ano GROUP BY MONTH(g.data) ORDER BY MONTH(g.data)")
    List<Object[]> gastosMensaisDoAno(@Param("ano") int ano);
}
