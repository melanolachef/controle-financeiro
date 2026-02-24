package com.lucas.financeiro.service;

import com.lucas.financeiro.model.Gasto;
import com.lucas.financeiro.repository.GastoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class GastoService {

    @Autowired
    private GastoRepository gastoRepository;

    public List<Gasto> listarTodos() {
        return gastoRepository.findAll();
    }

    public List<Gasto> listarRecentes() {
        return gastoRepository.findTop10ByOrderByDataDesc();
    }

    public List<Gasto> listarPorPeriodo(LocalDate inicio, LocalDate fim) {
        return gastoRepository.findByDataBetweenOrderByDataDesc(inicio, fim);
    }

    public Double totalDoMes() {
        LocalDate hoje = LocalDate.now();
        LocalDate inicioMes = hoje.withDayOfMonth(1);
        LocalDate fimMes = hoje.withDayOfMonth(hoje.lengthOfMonth());
        return gastoRepository.somaGastosPeriodo(inicioMes, fimMes);
    }

    public List<Object[]> gastosPorCategoria() {
        LocalDate hoje = LocalDate.now();
        LocalDate inicioMes = hoje.withDayOfMonth(1);
        LocalDate fimMes = hoje.withDayOfMonth(hoje.lengthOfMonth());
        return gastoRepository.gastosPorCategoria(inicioMes, fimMes);
    }

    public List<Object[]> gastosMensaisAno() {
        return gastoRepository.gastosMensaisDoAno(LocalDate.now().getYear());
    }

    public Gasto salvar(Gasto gasto) {
        return gastoRepository.save(gasto);
    }

    public Gasto buscarPorId(Long id) {
        return gastoRepository.findById(id).orElse(null);
    }

    public void excluir(Long id) {
        gastoRepository.deleteById(id);
    }
}
