package com.projeto.devjr.projetodevjr.services;

import net.datafaker.Faker;
import org.springframework.stereotype.Service;

import java.util.Locale;

@Service
public class GeradorContaBancariaService {
    private final Faker faker;

    public GeradorContaBancariaService() {
        this.faker = new Faker(new Locale("pt", "BR"));
    }

    public String gerarNumeroConta() {

        String conta = faker.numerify("########");
        int digitoVerificador = calcularDigitoVerificador(conta);
        return conta + "-" + digitoVerificador;
    }

    private int calcularDigitoVerificador(String conta) {
        int soma = 0;
        int peso = 2;

        for (int i = conta.length() - 1; i >= 0; i--) {
            int digito = Character.getNumericValue(conta.charAt(i));
            soma += digito * peso;
            peso++;

            if (peso > 9) {
                peso = 2;
            }
        }
        int resto = soma % 11;
        return (resto < 2) ? 0 : (11 - resto);
    }
}
