package com.lucas.financeiro.service;

import com.lucas.financeiro.model.Investimento;
import com.lucas.financeiro.repository.InvestimentoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class InvestimentoService {

    @Autowired
    private InvestimentoRepository investimentoRepository;

    public List<Investimento> listarTodos() {
        return investimentoRepository.findAll();
    }

    public List<Investimento> listarPorTipo(String tipo) {
        return investimentoRepository.findByTipo(tipo);
    }

    public Double totalInvestido() {
        return investimentoRepository.totalInvestido();
    }

    public Double totalAtual() {
        return investimentoRepository.totalAtual();
    }

    public Double rentabilidadeGeral() {
        Double investido = totalInvestido();
        Double atual = totalAtual();
        if (investido == 0)
            return 0.0;
        return ((atual - investido) / investido) * 100;
    }

    public Investimento salvar(Investimento investimento) {
        return investimentoRepository.save(investimento);
    }

    public Investimento buscarPorId(Long id) {
        return investimentoRepository.findById(id).orElse(null);
    }

    public void excluir(Long id) {
        investimentoRepository.deleteById(id);
    }
}
