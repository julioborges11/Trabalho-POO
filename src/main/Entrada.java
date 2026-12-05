package main;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Scanner;
import java.util.function.Function;

final class Entrada {
    private final Scanner entrada = new Scanner(System.in);

    String ler(String rotulo) {
        System.out.print(rotulo + ": ");
        String valor = entrada.nextLine().trim();
        if (valor.isEmpty()) throw new IllegalArgumentException("Preencha o campo " + rotulo + ".");
        return valor;
    }

    int inteiro(String rotulo) {
        try {
            return Integer.parseInt(ler(rotulo));
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Informe um número inteiro em " + rotulo + ".");
        }
    }

    BigDecimal decimal(String rotulo) {
        try {
            return new BigDecimal(ler(rotulo).replace(',', '.'));
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Valor inválido em " + rotulo + ".");
        }
    }

    LocalDate data(String rotulo) {
        return LocalDate.parse(ler(rotulo + " (aaaa-mm-dd)"));
    }

    LocalDateTime horario(String rotulo) {
        return LocalDateTime.parse(ler(rotulo + " (aaaa-mm-dd hh:mm)").replace(' ', 'T'));
    }

    <T> T escolher(String rotulo, List<T> opcoes, Function<T, String> descricao) {
        if (opcoes.isEmpty()) throw new IllegalStateException("Nenhuma opção disponível para " + rotulo + ".");
        for (int i = 0; i < opcoes.size(); i++) {
            System.out.printf("%d - %s%n", i + 1, descricao.apply(opcoes.get(i)));
        }
        int indice = inteiro(rotulo) - 1;
        if (indice < 0 || indice >= opcoes.size()) throw new IllegalArgumentException("Opção inválida.");
        return opcoes.get(indice);
    }
}
