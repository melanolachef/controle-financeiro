package com.lucas.financeiro.controller;

import com.lucas.financeiro.model.Configuracao;
import com.lucas.financeiro.service.ConfiguracaoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ModelAttribute;

@ControllerAdvice
public class GlobalControllerAdvice {

    @Autowired
    private ConfiguracaoService configuracaoService;

    @ModelAttribute("globalConfig")
    public Configuracao globalConfig() {
        return configuracaoService.getConfig();
    }
}
