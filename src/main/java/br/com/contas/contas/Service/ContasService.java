package br.com.contas.contas.Service;

import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Service
public class ContasService {

    public BigDecimal calcular (String valor1, String valor2, String operacao) {
        BigDecimal v1 = toBigDecimal(valor1);
        BigDecimal v2 = toBigDecimal(valor2);
        return switch (operacao) {
            case "soma" -> v1.add(v2);
            case "sub" -> v1.subtract(v2);
        }
    }

}
