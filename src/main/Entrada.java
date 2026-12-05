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
        String valor = ler(rotulo);
        try {
            return Integer.parseInt(valor);
        } catch (NumberFormatException e) {
            throw new DadosInvalidosException(rotulo, valor, "deve ser um número inteiro");
        }
    }

    BigDecimal decimal(String rotulo) {
        String valor = ler(rotulo);
        try {
            return new BigDecimal(valor.replace(',', '.'));
        } catch (NumberFormatException e) {
            throw new DadosInvalidosException(rotulo, valor, "deve ser um decimal");
        }
    }

    LocalDate data(String rotulo) {
        String valor = ler(rotulo + " (aaaa-mm-dd)");
        try {
            return LocalDate.parse(valor);
        } catch (DateTimeParseException e) {
            throw new DadosInvalidosException(rotulo, valor, "use o formato aaaa-mm-dd");
        }
    }

    LocalDateTime horario(String rotulo) {
        String valor = ler(rotulo + " (aaaa-mm-dd hh:mm)");
        try {
            return LocalDateTime.parse(valor.replace(' ', 'T'));
        } catch (DateTimeParseException e) {
            throw new DadosInvalidosException(rotulo, valor, "use o formato aaaa-mm-dd hh:mm");
        }
    }

    <T> T escolher(String rotulo, List<T> opcoes, Function<T, String> descricao) {
        if (opcoes.isEmpty()) throw new DadosInvalidosException(rotulo, "nenhuma opção disponível");
        for (int i = 0; i < opcoes.size(); i++) {
            System.out.printf("%d - %s%n", i + 1, descricao.apply(opcoes.get(i)));
        }
        int opcao = inteiro(rotulo);
        if (opcao < 1 || opcao > opcoes.size()) throw new DadosInvalidosException(rotulo, String.valueOf(opcao), "opção fora da lista");
        return opcoes.get(opcao - 1);
    }
}
