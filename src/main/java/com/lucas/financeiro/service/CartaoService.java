package com.lucas.financeiro.service;

import com.lucas.financeiro.model.Cartao;
import com.lucas.financeiro.repository.CartaoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CartaoService {

    @Autowired
    private CartaoRepository cartaoRepository;

    public List<Cartao> listarTodos() {
        return cartaoRepository.findAll();
    }

    public List<Cartao> listarAtivos() {
        return cartaoRepository.findByAtivoTrue();
    }

    public Cartao salvar(Cartao cartao) {
        return cartaoRepository.save(cartao);
    }

    public Cartao buscarPorId(Long id) {
        return cartaoRepository.findById(id).orElse(null);
    }

    public void excluir(Long id) {
        cartaoRepository.deleteById(id);
    }

    public long contarAtivos() {
        return cartaoRepository.findByAtivoTrue().size();
    }
}
