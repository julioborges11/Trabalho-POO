package main;

import excecao.ValorDoacaoInvalidoException;
import gerenciadores.GerenciadorDoacoes;
import gerenciadores.GerenciadorPagamentos;
import modelo.Campanha;
import modelo.Doador;
import modelo.Donatario;
import modelo.FormaPagamento;
import modelo.Vestuario;

import java.math.BigDecimal;
import java.time.LocalDate;

public class TesteDoacoes {
    private final GerenciadorDoacoes doacoes = new GerenciadorDoacoes(new GerenciadorPagamentos());
    private final Doador doador = new Doador("Bia", "bia@example.org", "98765432100");
    private final Campanha campanha;

    // Prepara uma campanha ativa e dentro do prazo para receber as doações do cenário.
    private TesteDoacoes() {
        var criador = new Donatario("Ana", "ana@example.org", "12345678901", "Conta 1", "pix-ana");
        var hoje = LocalDate.now();
        campanha = new Campanha("inverno", "Agasalhos", "Inverno", criador, hoje, hoje.plusWeeks(1),
                10, BigDecimal.valueOf(100));
        campanha.iniciar();
    }

    public static void main(String[] args) {
        // Cada instância começa com histórico vazio e saldo zero, isolando os três cenários.
        new TesteDoacoes().testarPagamentosEItem();
        new TesteDoacoes().testarValorAbaixoDoMinimo();
        new TesteDoacoes().testarCampanhaEncerrada();
        System.out.println("Testes de doações passaram.");
    }

    private void testarPagamentosEItem() {
        // Exercita as quatro formas de pagamento, começando pelo valor mínimo aceito de R$ 5,00.
        doacoes.realizarDoacao(campanha, doador, FormaPagamento.PIX, new BigDecimal("5.00"));
        doacoes.realizarDoacao(campanha, doador, FormaPagamento.BOLETO, new BigDecimal("6.10"));
        doacoes.realizarDoacao(campanha, doador, FormaPagamento.CARTAO_CREDITO, new BigDecimal("7.20"));
        doacoes.realizarDoacao(campanha, doador, FormaPagamento.CARTAO_DEBITO, new BigDecimal("8.35"));
        // Guarda o histórico antes da doação de item e compara os pagamentos com os da campanha.
        var monetarias = doacoes.listarDoacoes();
        if (monetarias.size() != 4 || !monetarias.equals(campanha.listarDoacoesMonetarias())) {
            throw new AssertionError("A campanha deveria registrar os quatro pagamentos.");
        }

        doacoes.realizarDoacao(campanha, doador, new Vestuario(BigDecimal.TEN, "Casaco", "Jaqueta", "M"));
        // O histórico anterior deve manter quatro registros. As novas consultas devem incluir o casaco.
        var historico = doacoes.listarDoacoes();
        if (monetarias.size() != 4 || historico.size() != 5 || campanha.listarDoacoesItens().size() != 1
                || !historico.equals(campanha.getDoacoes()) || !historico.equals(doacoes.listarDoacoesPorDoador(doador))) {
            throw new AssertionError("O histórico deveria conter quatro pagamentos e um item.");
        }
        // Somente os quatro pagamentos compõem os R$ 26,65. compareTo compara o valor independentemente da escala.
        if (campanha.calcularValorArrecadado().compareTo(new BigDecimal("26.65")) != 0) {
            throw new AssertionError("O total monetário esperado é R$ 26,65.");
        }
        // Verifica se cada ID do histórico recupera a mesma doação cadastrada.
        for (var doacao : historico) {
            if (doacoes.buscarDoacaoPorId(doacao.getId()) != doacao) {
                throw new AssertionError("A consulta por ID deveria recuperar a doação cadastrada.");
            }
        }
    }

    // Um centavo abaixo do mínimo deve provocar ValorDoacaoInvalidoException antes do registro.
    private void testarValorAbaixoDoMinimo() {
        try {
            doacoes.realizarDoacao(campanha, doador, FormaPagamento.PIX, new BigDecimal("4.99"));
            throw new AssertionError("Uma doação de R$ 4,99 deveria ser recusada.");
        } catch (ValorDoacaoInvalidoException esperada) {
            verificarAusenciaDeDoacoes();
        }
    }

    private void testarCampanhaEncerrada() {
        // Usa um valor válido para verificar a recusa causada pelo encerramento da campanha.
        campanha.encerrar();
        try {
            doacoes.realizarDoacao(campanha, doador, FormaPagamento.BOLETO, BigDecimal.TEN);
            throw new AssertionError("Uma campanha encerrada deveria recusar a doação.");
        } catch (IllegalStateException esperada) {
            verificarAusenciaDeDoacoes();
        }
    }

    // Nos dois cenários de recusa, confere os históricos do gerenciador e da campanha e o saldo arrecadado.
    private void verificarAusenciaDeDoacoes() {
        if (!doacoes.listarDoacoes().isEmpty() || !campanha.getDoacoes().isEmpty()
                || campanha.calcularValorArrecadado().compareTo(BigDecimal.ZERO) != 0) {
            throw new AssertionError("Uma tentativa recusada alterou o histórico ou o total.");
        }
    }
}
