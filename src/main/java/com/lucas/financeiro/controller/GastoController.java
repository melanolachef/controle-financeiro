package com.lucas.financeiro.controller;

import com.lucas.financeiro.model.Gasto;
import com.lucas.financeiro.service.GastoService;
import com.lucas.financeiro.service.CategoriaService;
import com.lucas.financeiro.service.CartaoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/gastos")
public class GastoController {

    @Autowired
    private GastoService gastoService;

    @Autowired
    private CategoriaService categoriaService;

    @Autowired
    private CartaoService cartaoService;

    @GetMapping
    public String listar(Model model) {
        model.addAttribute("gastos", gastoService.listarRecentes());
        model.addAttribute("categorias", categoriaService.listarTodas());
        model.addAttribute("cartoes", cartaoService.listarAtivos());
        model.addAttribute("novoGasto", new Gasto());
        return "gastos";
    }

    @PostMapping("/salvar")
    public String salvar(@ModelAttribute Gasto gasto) {
        gastoService.salvar(gasto);
        return "redirect:/gastos";
    }

    @GetMapping("/editar/{id}")
    public String editar(@PathVariable Long id, Model model) {
        model.addAttribute("gastos", gastoService.listarRecentes());
        model.addAttribute("categorias", categoriaService.listarTodas());
        model.addAttribute("cartoes", cartaoService.listarAtivos());
        model.addAttribute("novoGasto", gastoService.buscarPorId(id));
        return "gastos";
    }

    @GetMapping("/excluir/{id}")
    public String excluir(@PathVariable Long id) {
        gastoService.excluir(id);
        return "redirect:/gastos";
    }
}
