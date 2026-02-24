package com.lucas.financeiro.controller;

import com.lucas.financeiro.model.Parcela;
import com.lucas.financeiro.service.ParcelaService;
import com.lucas.financeiro.service.CategoriaService;
import com.lucas.financeiro.service.CartaoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/parcelas")
public class ParcelaController {

    @Autowired
    private ParcelaService parcelaService;

    @Autowired
    private CategoriaService categoriaService;

    @Autowired
    private CartaoService cartaoService;

    @GetMapping
    public String listar(Model model) {
        model.addAttribute("parcelasAtivas", parcelaService.listarAtivas());
        model.addAttribute("parcelasQuitadas", parcelaService.listarQuitadas());
        model.addAttribute("categorias", categoriaService.listarTodas());
        model.addAttribute("cartoes", cartaoService.listarAtivos());
        model.addAttribute("novaParcela", new Parcela());
        return "parcelas";
    }

    @PostMapping("/salvar")
    public String salvar(@ModelAttribute Parcela parcela) {
        if (parcela.getValorTotal() != null && parcela.getNumeroParcelas() != null && parcela.getNumeroParcelas() > 0) {
            parcela.setValorParcela(parcela.getValorTotal() / parcela.getNumeroParcelas());
        }
        if (parcela.getParcelaAtual() == null) {
            parcela.setParcelaAtual(1);
        }
        if (parcela.getStatus() == null) {
            parcela.setStatus("ATIVA");
        }
        parcelaService.salvar(parcela);
        return "redirect:/parcelas";
    }

    @GetMapping("/editar/{id}")
    public String editar(@PathVariable Long id, Model model) {
        model.addAttribute("parcelasAtivas", parcelaService.listarAtivas());
        model.addAttribute("parcelasQuitadas", parcelaService.listarQuitadas());
        model.addAttribute("categorias", categoriaService.listarTodas());
        model.addAttribute("cartoes", cartaoService.listarAtivos());
        model.addAttribute("novaParcela", parcelaService.buscarPorId(id));
        return "parcelas";
    }

    @GetMapping("/excluir/{id}")
    public String excluir(@PathVariable Long id) {
        parcelaService.excluir(id);
        return "redirect:/parcelas";
    }
}
