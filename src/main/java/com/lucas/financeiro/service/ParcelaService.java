package com.lucas.financeiro.service;

import com.lucas.financeiro.model.Parcela;
import com.lucas.financeiro.repository.ParcelaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ParcelaService {

    @Autowired
    private ParcelaRepository parcelaRepository;

    public List<Parcela> listarTodas() {
        return parcelaRepository.findAll();
    }

    public List<Parcela> listarAtivas() {
        return parcelaRepository.findByStatusOrderByDataInicioDesc("ATIVA");
    }

    public List<Parcela> listarQuitadas() {
        return parcelaRepository.findByStatusOrderByDataInicioDesc("QUITADA");
    }

    public Double totalParcelasRestantes() {
        return parcelaRepository.totalParcelasRestantes();
    }

    public Parcela salvar(Parcela parcela) {
        return parcelaRepository.save(parcela);
    }

    public Parcela buscarPorId(Long id) {
        return parcelaRepository.findById(id).orElse(null);
    }

    public void excluir(Long id) {
        parcelaRepository.deleteById(id);
    }

    public long contarAtivas() {
        return parcelaRepository.findByStatus("ATIVA").size();
    }
}
