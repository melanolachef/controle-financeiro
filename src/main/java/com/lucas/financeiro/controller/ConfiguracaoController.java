package com.lucas.financeiro.controller;

import com.lucas.financeiro.model.Configuracao;
import com.lucas.financeiro.service.ConfiguracaoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/configuracoes")
public class ConfiguracaoController {

    @Autowired
    private ConfiguracaoService configuracaoService;

    @GetMapping
    public String configuracoes(Model model) {
        model.addAttribute("config", configuracaoService.getConfig());
        return "configuracoes";
    }

    @PostMapping("/salvar")
    public String salvar(@ModelAttribute Configuracao config) {
        Configuracao existing = configuracaoService.getConfig();
        existing.setNomeUsuario(config.getNomeUsuario());
        existing.setCorPrimaria(config.getCorPrimaria());
        existing.setTemaEscuro(config.getTemaEscuro());
        configuracaoService.salvar(existing);
        return "redirect:/configuracoes";
    }
}
