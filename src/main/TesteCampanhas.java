package main;

import contrato.CriadorCampanha;
import excecao.EntradaEncerradaException;
import excecao.CampanhaDuplicadaException;
import excecao.PlataformaCampanhaException;
import excecao.PlataformaDoacaoException;
import gerenciadores.*;
import modelo.*;
import java.time.LocalDate;
import java.util.List;


public class TesteCampanhas {
    private final Entrada entrada = new Entrada();
    private final GerenciadorCampanhas campanhas = new GerenciadorCampanhas();
    private final List<CriadorCampanha> criadores;

    private TesteCampanhas() {
        GerenciadorUsuarios usuarios = new GerenciadorUsuarios();
        criadores = List.of(
                usuarios.cadastrarDonatario("Rui", "rui@example.org", "12345678902", "Conta 1", "rui@example.org"),
                usuarios.cadastrarInstituicao("Casa Solidária", "casa@example.org", "12345678000190", "Conta 2", "casa@example.org", "Assistência"));
    }

    public static void main(String[] args) {
        new TesteCampanhas().executar();
    }

    private void executar() {
        while (true) {
            System.out.println("\nCampanhas");
            System.out.println("1 - Cadastrar");
            System.out.println("2 - Listar todas");
            System.out.println("3 - Buscar por ID");
            System.out.println("4 - Buscar por criador");
            System.out.println("5 - Listar ativas");
            System.out.println("6 - Buscar por status");
            System.out.println("7 - Buscar por título");
            System.out.println("8 - Editar");
            System.out.println("9 - Iniciar");
            System.out.println("10 - Encerrar");
            System.out.println("11 - Cancelar");
            System.out.println("0 - Sair");
            try {
                int opcao = entrada.inteiro("Opção");
                switch (opcao) {
                    case 0:
                        return;
                    case 1:
                        editarOuCadastrar(null, selecionarCriador());
                        break;
                    case 2:
                        listar(campanhas.listarCampanhas());
                        break;
                    case 3:
                        System.out.println(resumo(campanhas.buscarCampanhaPorId(entrada.ler("ID da campanha"))));
                        break;
                    case 4:
                        listar(campanhas.buscarCampanhaPorCriador(selecionarCriador()));
                        break;
                    case 5:
                        listar(campanhas.buscarCampanhasAtivas());
                        break;
                    case 6:
                        listar(campanhas.buscarCampanhasPorStatus(entrada.escolher("Status", List.of(CampanhaStatus.values()), Enum::name)));
                        break;
                    case 7:
                        listar(campanhas.buscarCampanhaPorTituloSemelhante(entrada.ler("Título ou parte do título")));
                        break;
                    case 8:
                    case 9:
                    case 10:
                    case 11:
                        alterar(opcao);
                        break;
                    default:
                        System.out.println("Opção inválida.");
                        break;
                }
            } catch (EntradaEncerradaException e) {
                return;
            } catch (PlataformaDoacaoException | CampanhaDuplicadaException | PlataformaCampanhaException
                     | SecurityException | IllegalArgumentException | IllegalStateException e) {
                System.out.println("Operação recusada: " + e.getMessage());
            }
        }
    }

    private CriadorCampanha selecionarCriador() {
        return entrada.escolher("Criador que realiza a operação", criadores, CriadorCampanha::getNome);
    }

    private void alterar(int opcao) {
        Campanha c = entrada.escolher("Campanha", campanhas.listarCampanhas(), this::resumo);
        CriadorCampanha solicitante = selecionarCriador();
        switch (opcao) {
            case 8:
                editarOuCadastrar(c, solicitante);
                break;
            case 9:
                campanhas.iniciarCampanha(c.getId(), solicitante);
                break;
            case 10:
                campanhas.encerrarCampanha(c.getId(), solicitante);
                break;
            case 11:
                campanhas.cancelarCampanha(c.getId(), solicitante);
                break;
        }
        System.out.println(resumo(c));
    }

    private void editarOuCadastrar(Campanha atual, CriadorCampanha criador) {
        String titulo = entrada.ler("Título");
        String motivo = entrada.ler("Motivo");
        LocalDate inicio = entrada.data("Início");
        LocalDate fim = entrada.data("Fim");
        int itens = entrada.inteiro("Meta de itens");
        var meta = entrada.decimal("Meta monetária (R$)");
        if (atual == null) {
            System.out.println(resumo(campanhas.cadastrarCampanha(titulo, motivo, criador, inicio, fim, itens, meta)));
        } else {
            campanhas.editarCampanha(atual.getId(), criador, titulo, motivo, inicio, fim, itens, meta);
        }
    }

    private String resumo(Campanha c) {
        return c.getTitulo() + " | " + c.getStatus() + " | " + c.getCriador().getNome() + " | ID " + c.getId();
    }

    private void listar(List<Campanha> lista) {
        if (lista.isEmpty()) System.out.println("Nenhuma campanha encontrada.");
        lista.forEach(c -> System.out.println(resumo(c)));
    }
}
