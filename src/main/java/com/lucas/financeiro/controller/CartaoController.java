package com.lucas.financeiro.controller;

import com.lucas.financeiro.model.Cartao;
import com.lucas.financeiro.service.CartaoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/cartoes")
public class CartaoController {

    @Autowired
    private CartaoService cartaoService;

    @GetMapping
    public String listar(Model model) {
        model.addAttribute("cartoes", cartaoService.listarTodos());
        model.addAttribute("novoCartao", new Cartao());
        return "cartoes";
    }

    @PostMapping("/salvar")
    public String salvar(@ModelAttribute Cartao cartao) {
        cartaoService.salvar(cartao);
        return "redirect:/cartoes";
    }

    @GetMapping("/editar/{id}")
    public String editar(@PathVariable Long id, Model model) {
        model.addAttribute("cartoes", cartaoService.listarTodos());
        model.addAttribute("novoCartao", cartaoService.buscarPorId(id));
        return "cartoes";
    }

    @GetMapping("/excluir/{id}")
    public String excluir(@PathVariable Long id) {
        cartaoService.excluir(id);
        return "redirect:/cartoes";
    }
}
