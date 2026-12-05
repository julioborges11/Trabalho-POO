package main;

import excecao.EntradaEncerradaException;
import excecao.DoacaoInexistenteException;
import excecao.PagamentoException;
import excecao.PlataformaDoacaoException;
import gerenciadores.*;
import modelo.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;


public class TesteDoacoes {
    private final Entrada entrada = new Entrada();
    private final GerenciadorCampanhas campanhas = new GerenciadorCampanhas();
    private final GerenciadorDoacoes doacoes = new GerenciadorDoacoes(new GerenciadorPagamentos());
    private final Doador doador;

    private TesteDoacoes() {
        GerenciadorUsuarios usuarios = new GerenciadorUsuarios();
        doador = usuarios.cadastrarDoador("Ana", "ana@example.org", "12345678901");
        Donatario criador = usuarios.cadastrarDonatario("Rui", "rui@example.org", "12345678902", "Conta de exemplo", "rui@example.org");
        LocalDate hoje = LocalDate.now();
        for (String titulo : List.of("Campanha de inverno", "Apoio à comunidade")) {
            Campanha c = cadastrarExemplo(titulo, criador, hoje);
            campanhas.iniciarCampanha(c.getId(), criador);
        }
        cadastrarExemplo("Material escolar", criador, hoje.plusDays(1));
        Campanha cancelada = cadastrarExemplo("Feira solidária", criador, hoje);
        campanhas.cancelarCampanha(cancelada.getId(), criador);
        Campanha encerrada = cadastrarExemplo("Cestas de alimentos", criador, hoje);
        campanhas.iniciarCampanha(encerrada.getId(), criador);
        campanhas.encerrarCampanha(encerrada.getId(), criador);
    }

    private Campanha cadastrarExemplo(String titulo, Donatario criador, LocalDate inicio) {
        return campanhas.cadastrarCampanha(titulo, "Apoio a famílias", criador, inicio,
                inicio.plusDays(7), 10, new BigDecimal("500"));
    }

    public static void main(String[] args) {
        new TesteDoacoes().executar();
    }

    private void executar() {
        while (true) {
            System.out.println("\nDoações de " + doador.getNome());
            System.out.println("1 - Ver campanhas e metas");
            System.out.println("2 - Doar por meio de pagamento");
            System.out.println("3 - Doar dinheiro em espécie");
            System.out.println("4 - Doar item físico");
            System.out.println("5 - Histórico de doações");
            System.out.println("6 - Buscar doação por ID");
            System.out.println("7 - Consultar doações do doador");
            System.out.println("0 - Sair");
            try {
                int opcao = entrada.inteiro("Opção");
                switch (opcao) {
                    case 0:
                        return;
                    case 1:
                        campanhas.listarCampanhas().forEach(this::mostrarSaldo);
                        break;
                    case 2:
                    case 3:
                    case 4:
                        doar(opcao);
                        break;
                    case 5:
                        historico(doacoes.listarDoacoes());
                        break;
                    case 6:
                        mostrarDoacao(doacoes.buscarDoacaoPorId(entrada.ler("ID da doação")));
                        break;
                    case 7:
                        historico(doacoes.listarDoacoesPorDoador(doador));
                        break;
                    default:
                        System.out.println("Opção inválida.");
                        break;
                }
            } catch (EntradaEncerradaException e) {
                return;
            } catch (PlataformaDoacaoException | DoacaoInexistenteException | PagamentoException
                     | IllegalArgumentException | IllegalStateException e) {
                System.out.println("Operação recusada: " + e.getMessage());
            }
        }
    }

    private void doar(int opcao) {
        Campanha c = entrada.escolher("Campanha de destino", campanhas.listarCampanhas(), this::tituloComStatus);
        switch (opcao) {
            case 2:
                FormaPagamento forma = entrada.escolher("Forma de pagamento", List.of(FormaPagamento.values()), Enum::name);
                doacoes.realizarDoacao(c, doador, forma, entrada.decimal("Valor (R$)"));
                break;
            case 3:
                doacoes.realizarDoacao(c, doador, new Dinheiro(entrada.decimal("Valor em espécie (R$)"), "Dinheiro em espécie"));
                break;
            case 4:
                doacoes.realizarDoacao(c, doador, lerItem());
                break;
        }
        System.out.println("Doação registrada.");
        mostrarSaldo(c);
    }

    private Item lerItem() {
        String tipo = entrada.escolher("Tipo de item", List.of("Vestuário", "Alimento", "Remédio"), s -> s);
        String descricao = entrada.ler("Descrição");
        switch (tipo) {
            case "Vestuário":
                return new Vestuario(BigDecimal.ZERO, descricao, entrada.ler("Tipo de roupa"), entrada.ler("Tamanho"));
            case "Alimento":
                return new Alimentos(descricao, entrada.ler("Nome do alimento"), entrada.data("Validade"));
            default:
                return new Remedio(descricao, entrada.ler("Nome do remédio"), entrada.data("Validade"));
        }
    }

    private String tituloComStatus(Campanha c) {
        String status = c.getStatus() == CampanhaStatus.INATIVA ? "ENCERRADA" : c.getStatus().name();
        return c.getTitulo() + " (" + status + ")";
    }

    private void mostrarSaldo(Campanha c) {
        System.out.printf("%s | R$ %.2f de %.2f | %d de %d itens%n", tituloComStatus(c),
                c.calcularValorArrecadado(), c.getMetaMonetaria(), c.listarDoacoesItens().size(), c.getMetaItens());
    }

    private void historico(List<Doacao> lista) {
        if (lista.isEmpty()) System.out.println("Nenhuma doação registrada.");
        lista.forEach(this::mostrarDoacao);
    }

    private void mostrarDoacao(Doacao d) {
        System.out.printf("%s | %s | %s%n", d.getId(), d.getCampanha().getTitulo(), d.getDetalhesDoacao());
    }
}
