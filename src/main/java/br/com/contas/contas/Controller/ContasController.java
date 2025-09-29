package br.com.contas.contas.Controller;

import br.com.contas.contas.Service.ContasService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.math.BigDecimal;

@Controller
public class ContasController {

    private final ContasService service;
    public ContasController (ContasService service) {
        this.service = service;
    }
    @PostMapping
    public String calcular (@RequestParam String valor1, @RequestParam String valor2,
                            String operacao, Model model) {
        BigDecimal resultado = service.calcular(valor1, valor2, operacao);
        model.addAttribute("resultado", resultado);
    }

}
