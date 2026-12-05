package main;

import excecao.EntradaEncerradaException;
import excecao.PlataformaDoacaoException;
import gerenciadores.GerenciadorEventos;
import modelo.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.NoSuchElementException;


public class TesteEventos {
    private final Entrada entrada = new Entrada();
    private final GerenciadorEventos eventos = new GerenciadorEventos();

    public static void main(String[] args) {
        new TesteEventos().executar();
    }

    private void executar() {
        while (true) {
            System.out.println("\nEventos beneficentes");
            System.out.println("1 - Cadastrar");
            System.out.println("2 - Listar todos");
            System.out.println("3 - Consultar próximo evento");
            System.out.println("4 - Listar próximos eventos");
            System.out.println("5 - Editar");
            System.out.println("6 - Excluir");
            System.out.println("7 - Iniciar");
            System.out.println("8 - Encerrar");
            System.out.println("9 - Cancelar");
            System.out.println("10 - Consultar arrecadação");
            System.out.println("11 - Vender bilhete de rifa");
            System.out.println("0 - Sair");
            try {
                int opcao = entrada.inteiro("Opção");
                switch (opcao) {
                    case 0:
                        return;
                    case 1:
                        System.out.println(resumo(eventos.addEvento(lerEvento())));
                        break;
                    case 2:
                        listar(eventos.listarTodos());
                        break;
                    case 3:
                        System.out.println(eventos.obterProximoEvento().map(this::resumo).orElse("Nenhum evento futuro."));
                        break;
                    case 4:
                        listar(eventos.listarProximosEventos());
                        break;
                    case 5:
                    case 6:
                    case 7:
                    case 8:
                    case 9:
                    case 10:
                        operar(opcao, entrada.escolher("Evento", eventos.listarTodos(), this::resumo));
                        break;
                    case 11:
                        Rifas rifa = entrada.escolher("Rifa", eventos.listarPorSubclasse(Rifas.class), this::resumo);
                        int numero = rifa.venderBilhete(entrada.decimal("Valor do bilhete (R$)"));
                        System.out.println("Bilhete nº " + numero + " vendido.");
                        break;
                    default:
                        System.out.println("Opção inválida.");
                        break;
                }
            } catch (EntradaEncerradaException e) {
                return;
            } catch (PlataformaDoacaoException | NoSuchElementException | IllegalArgumentException | IllegalStateException e) {
                System.out.println("Operação recusada: " + e.getMessage());
            }
        }
    }

    private Eventos lerEvento() {
        String tipo = entrada.escolher("Tipo de evento", List.of("Festa", "Corrida", "Partida", "Leilão", "Rifa"), s -> s);
        String titulo = entrada.ler("Título");
        BigDecimal meta = entrada.decimal("Meta de arrecadação (R$)");
        LocalDateTime inicio = entrada.horario("Início");
        LocalDateTime fim = entrada.horario("Fim");
        String causa = entrada.ler("Causa");
        switch (tipo) {
            case "Festa":
                return new Festa(titulo, meta, inicio, fim, entrada.inteiro("Quantidade de convidados"), causa,
                    entrada.decimal("Entrada (R$)"), BigDecimal.ZERO);
            case "Corrida":
                return new Corridas(titulo, meta, inicio, fim, entrada.inteiro("Quantidade de corredores"), causa,
                    entrada.decimal("Inscrição (R$)"), BigDecimal.ZERO, entrada.decimal("Distância").floatValue());
            case "Partida":
                return new PartidasEsportivas(titulo, meta, inicio, fim, entrada.ler("Esporte"), causa,
                    BigDecimal.ZERO, entrada.ler("Primeiro time"), entrada.ler("Segundo time"), entrada.decimal("Ingresso (R$)"));
            case "Leilão":
                return new Leilao(titulo, meta, inicio, fim, causa, BigDecimal.ZERO);
            default:
                return new Rifas(titulo, meta, inicio, fim, causa, BigDecimal.ZERO);
        }
    }

    private void operar(int opcao, Eventos evento) {
        switch (opcao) {
            case 5:
                eventos.editarEvento(evento.getId(), entrada.ler("Novo título"), entrada.horario("Novo início"), entrada.horario("Novo fim"));
                break;
            case 6:
                eventos.excluirEvento(evento.getId());
                System.out.println("Evento excluído.");
                return;
            case 7:
                evento.iniciar();
                break;
            case 8:
                evento.encerrar();
                break;
            case 9:
                evento.cancelar();
                break;
            case 10:
                System.out.printf("Total: R$ %.2f | Meta: R$ %.2f%n", evento.calcularTotalArrecadado(), evento.getMetaArrecadacao());
                break;
        }
        System.out.println(resumo(evento));
    }

    private String resumo(Eventos e) {
        return e.getId() + " | " + e.getTitulo() + " | " + e.getDataInicio() + " | " + e.getStatusEvento();
    }

    private void listar(List<Eventos> lista) {
        if (lista.isEmpty()) System.out.println("Nenhum evento encontrado.");
        lista.forEach(e -> System.out.println(resumo(e)));
    }
}
