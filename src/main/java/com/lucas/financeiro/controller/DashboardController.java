package com.lucas.financeiro.controller;

import com.lucas.financeiro.service.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@Controller
public class DashboardController {

    @Autowired
    private GastoService gastoService;

    @Autowired
    private CartaoService cartaoService;

    @Autowired
    private ParcelaService parcelaService;

    @Autowired
    private InvestimentoService investimentoService;

    @GetMapping("/")
    public String dashboard(Model model) {
        // KPIs
        model.addAttribute("totalGastosMes", gastoService.totalDoMes());
        model.addAttribute("totalParcelasRestantes", parcelaService.totalParcelasRestantes());
        model.addAttribute("totalInvestido", investimentoService.totalAtual());
        model.addAttribute("totalCartoes", cartaoService.contarAtivos());

        // Últimos gastos
        model.addAttribute("ultimosGastos", gastoService.listarRecentes());

        // Dados para Chart.js - gráfico de gastos por mês
        List<Object[]> gastosMensais = gastoService.gastosMensaisAno();
        String[] meses = { "Jan", "Fev", "Mar", "Abr", "Mai", "Jun", "Jul", "Ago", "Set", "Out", "Nov", "Dez" };
        double[] valoresMensais = new double[12];
        for (Object[] gm : gastosMensais) {
            int mesIndex = ((Number) gm[0]).intValue() - 1;
            valoresMensais[mesIndex] = ((Number) gm[1]).doubleValue();
        }
        model.addAttribute("mesesLabels", meses);
        model.addAttribute("valoresMensais", valoresMensais);

        // Gastos por categoria
        List<Object[]> gastosPorCategoria = gastoService.gastosPorCategoria();
        model.addAttribute("gastosPorCategoria", gastosPorCategoria);

        return "dashboard";
    }
}
