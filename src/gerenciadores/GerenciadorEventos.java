package gerenciadores;


import modelo.Beneficiario;
import modelo.Doador;
import modelo.Donatario;
import modelo.Eventos;
import modelo.InstituicaoParceira;
import modelo.Usuario;
import contrato.CriarEventos;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.*;



public class GerenciadorEventos {
    private final Map<Integer, Eventos> eventosPorId = new HashMap<>();
    private int proximoId = 1;

    public Eventos addEvento(Eventos evento) {
        eventosPorId.put(evento.getId(), evento);
        return evento;
    } //Esse vai ser o instanciador de eventos, como ele é abstrato, precisa uma classe auxiliar e chamar os dois, quando o usuario esquecer um evento, tipo: Eventos novoEvento = FabricaEventos.criarPartidaEsportiva(
        //titulo, meta, inicio, fim, causa, time1, time2, esporte, entradas
        //); Isso tem que sair atribuido a um botão

    public Optional<Eventos> obterProximoEvento() {
        LocalDateTime agora = LocalDateTime.now();
        return eventosPorId.values().stream()
                .filter(e -> !e.getDataInicio().isBefore(agora))
                .min(Comparator.comparing(Eventos::getDataInicio));
    }

    public List<Eventos> listarProximosEventos() {
        LocalDateTime agora = LocalDateTime.now();
        return eventosPorId.values().stream()
                .filter(e -> !e.getDataInicio().isBefore(agora))
                .sorted(Comparator.comparing(Eventos::getDataInicio)
                        .thenComparingInt(Eventos::getId))
                .toList();
    }

    public void editarEvento(int id, String novoTitulo, LocalDateTime novaDataInicio, LocalDateTime novaDataFim) {
        Eventos evento = buscarObrigatorio(id);
        evento.setTitulo(novoTitulo);
        evento.setDataInicio(novaDataInicio);
        evento.setDataFim(novaDataFim);
    }

    public void excluirEvento(int id) {
        Eventos removido = eventosPorId.remove(id);
        if (removido == null) {
            throw new NoSuchElementException("Evento não encontrado: " + id);
        }
    }

    private Eventos buscarObrigatorio(int id) {
        Eventos evento = eventosPorId.get(id);
        if (evento == null) {
            throw new NoSuchElementException("Evento não encontrado: " + id);
        }
        return evento;
    }
}

