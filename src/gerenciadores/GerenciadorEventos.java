package gerenciadores;

import modelo.Eventos;
import java.time.LocalDateTime;
import java.util.Comparator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Optional;

public class GerenciadorEventos extends GerenciadorBase<Eventos> {

    public GerenciadorEventos() {
        super(Eventos.class);
    }

    public Eventos addEvento(Eventos evento) {
        @SuppressWarnings("unchecked")
        Class<? extends Eventos> subclasse = (Class<? extends Eventos>) evento.getClass();
        if (existeComAtributo(subclasse, "titulo", evento.getTitulo())) {
            throw new IllegalArgumentException(
                "Já existe um(a) " + subclasse.getSimpleName() + " com o título: " + evento.getTitulo()
            );
        }
        adicionarRegistro(evento);
        return evento;
    }

    public Optional<Eventos> obterProximoEvento() {
        LocalDateTime agora = LocalDateTime.now();
        return registros.stream()
                .filter(e -> !e.getDataInicio().isBefore(agora))
                .min(Comparator.comparing(Eventos::getDataInicio));
    }

    public List<Eventos> listarProximosEventos() {
        LocalDateTime agora = LocalDateTime.now();
        return registros.stream()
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
        Eventos evento = buscarObrigatorio(id);
        removerRegistro(evento);
    }

    private Eventos buscarObrigatorio(int id) {
        return buscarPrimeiroPorAtributo(Eventos.class, "id", id)
                .orElseThrow(() -> new NoSuchElementException("Evento não encontrado: " + id));
    }
}