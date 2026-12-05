package main;

import excecao.DadosInvalidosException;
import excecao.EntradaEncerradaException;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Scanner;
import java.util.function.Function;

final class Entrada {
    private final Scanner entrada = new Scanner(System.in);

    String ler(String rotulo) {
        System.out.print(rotulo + ": ");
        String valor;
        try {
            valor = entrada.nextLine().trim();
        } catch (NoSuchElementException e) {
            throw new EntradaEncerradaException();
        }
        if (valor.isEmpty()) throw new DadosInvalidosException(rotulo, "não pode ser vazio");
        return valor;
        }

    int inteiro(String rotulo) {
        try {
            return Integer.parseInt(ler(rotulo));
        } catch (NumberFormatException e) {
            throw new DadosInvalidosException(rotulo, ler(rotulo), "deve ser um número inteiro");
        }
    }

    BigDecimal decimal(String rotulo) {
        try {
            return new BigDecimal(ler(rotulo).replace(',', '.'));
        } catch (NumberFormatException e) {
            throw new DadosInvalidosException(rotulo, ler(rotulo), "deve ser um decimal");
        }
    }

    LocalDate data(String rotulo) {
        try {
            return LocalDate.parse(ler(rotulo + " (aaaa-mm-dd)"));
        } catch (DateTimeParseException e) {
            throw new DadosInvalidosException(rotulo, ler(rotulo + " (aaaa-mm-dd)"), "use o formato aaaa-mm-dd");
        }
    }

    LocalDateTime horario(String rotulo) {
        try {
            return LocalDateTime.parse(ler(rotulo + " (aaaa-mm-dd hh:mm)").replace(' ', 'T'));
        } catch (DateTimeParseException e) {
            throw new DadosInvalidosException(rotulo, ler(rotulo + " (aaaa-mm-dd hh:mm)"), "use o formato aaaa-mm-dd hh:mm");
        }
    }

    <T> T escolher(String rotulo, List<T> opcoes, Function<T, String> descricao) {
        if (opcoes.isEmpty()) throw new DadosInvalidosException(rotulo, "nenhuma opção disponível");
        for (int i = 0; i < opcoes.size(); i++) {
            System.out.printf("%d - %s%n", i + 1, descricao.apply(opcoes.get(i)));
        }
        int indice = inteiro(rotulo) - 1;
        if (indice < 0 || indice >= opcoes.size()) throw new DadosInvalidosException(rotulo, String.valueOf(indice), "opção fora da lista");
        return opcoes.get(indice);
    }
}
