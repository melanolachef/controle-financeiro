package com.lucas.financeiro.service;

import com.lucas.financeiro.model.Configuracao;
import com.lucas.financeiro.repository.ConfiguracaoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ConfiguracaoService {

    @Autowired
    private ConfiguracaoRepository configuracaoRepository;

    public Configuracao getConfig() {
        return configuracaoRepository.findAll().stream().findFirst()
                .orElseGet(() -> {
                    Configuracao c = new Configuracao();
                    c.setNomeUsuario("Lucas");
                    c.setCorPrimaria("#4f46e5");
                    c.setTemaEscuro(false);
                    return configuracaoRepository.save(c);
                });
    }

    public Configuracao salvar(Configuracao config) {
        return configuracaoRepository.save(config);
    }
}
