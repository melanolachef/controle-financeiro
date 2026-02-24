package com.lucas.financeiro.controller;

import com.lucas.financeiro.model.Investimento;
import com.lucas.financeiro.service.InvestimentoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/investimentos")
public class InvestimentoController {

    @Autowired
    private InvestimentoService investimentoService;

    @GetMapping
    public String listar(Model model) {
        model.addAttribute("investimentos", investimentoService.listarTodos());
        model.addAttribute("totalInvestido", investimentoService.totalInvestido());
        model.addAttribute("totalAtual", investimentoService.totalAtual());
        model.addAttribute("rentabilidade", investimentoService.rentabilidadeGeral());
        model.addAttribute("novoInvestimento", new Investimento());
        return "investimentos";
    }

    @PostMapping("/salvar")
    public String salvar(@ModelAttribute Investimento investimento) {
        if (investimento.getValorInvestido() != null && investimento.getValorAtual() != null
                && investimento.getValorInvestido() > 0) {
            investimento.setRentabilidade(((investimento.getValorAtual() - investimento.getValorInvestido())
                    / investimento.getValorInvestido()) * 100);
        }
        investimentoService.salvar(investimento);
        return "redirect:/investimentos";
    }

    @GetMapping("/editar/{id}")
    public String editar(@PathVariable Long id, Model model) {
        model.addAttribute("investimentos", investimentoService.listarTodos());
        model.addAttribute("totalInvestido", investimentoService.totalInvestido());
        model.addAttribute("totalAtual", investimentoService.totalAtual());
        model.addAttribute("rentabilidade", investimentoService.rentabilidadeGeral());
        model.addAttribute("novoInvestimento", investimentoService.buscarPorId(id));
        return "investimentos";
    }

    @GetMapping("/excluir/{id}")
    public String excluir(@PathVariable Long id) {
        investimentoService.excluir(id);
        return "redirect:/investimentos";
    }
}
