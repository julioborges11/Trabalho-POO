package gerenciadores;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.UUID;

import contrato.CriadorCampanha;
import excecao.CampanhaDuplicadaException;
import excecao.CampanhaInexistente;
import modelo.Campanha;
import modelo.CampanhaStatus;

public class GerenciadorCampanhas {

    private List<Campanha> campanhas;

    public GerenciadorCampanhas(){
        campanhas = new ArrayList<>();
    }

    private void verificarAutorizacao(Campanha campanha, CriadorCampanha solicitante) {

        if (solicitante == null || !campanha.getCriador().getDocumento().equals(solicitante.getDocumento())) {

            throw new SecurityException("Solicitante não autorizado!");
        }
    }

    //verifica se uma campanha ja foi cadastrada com um certo id
    private boolean campanhaJaCadastrada(String id){
        for(Campanha c : campanhas){
            if(c.getId().toLowerCase(Locale.ROOT).equals(id.toLowerCase(Locale.ROOT)))
                return true;
        }
        return false;
    }

    private String gerarId(){
        String id;
        do{
            id = UUID.randomUUID().toString();
        }
        while(campanhaJaCadastrada(id));

        return id;
    }

    //verifica se uma campanha ja foi cadastrada com um certo titulo por um certo criador
    //portanto um criador de campanhas não pode ter 2 campanhas com o mesmo titulo
    private boolean campanhaJaCadastrada(String titulo, CriadorCampanha criador){
        return campanhas.stream().anyMatch(c -> c.getTitulo().toLowerCase(Locale.ROOT).equals(titulo.toLowerCase(Locale.ROOT))
        && c.getCriador().getDocumento().equals(criador.getDocumento()));
    }

    public List<Campanha> listarCampanhas(){
        return List.copyOf(campanhas);
    }

    public Campanha cadastrarCampanha(String titulo, String motivo, CriadorCampanha criador, LocalDate dataInicio, LocalDate dataFim, int metaItens, BigDecimal metaMonetaria){

        String id = gerarId();

        if(campanhaJaCadastrada(titulo, criador))
            throw new CampanhaDuplicadaException("Uma campanha de titulo (" + titulo + ") ja foi cadastrada pelo usuario de documento (" + criador.getDocumento() + ")!");

        Campanha nova = new Campanha(id, titulo, motivo, criador, dataInicio, dataFim, metaItens, metaMonetaria);

        campanhas.add(nova);
        return nova;
    }

    public Campanha buscarCampanhaPorId(String id){
        for(Campanha c : campanhas){
            if(c.getId().equals(id))
                return c;
        }

        throw new CampanhaInexistente("A campanha de id " + id + " não existe!");
    }

    public List<Campanha> buscarCampanhaPorCriador(CriadorCampanha criador){
        return campanhas.stream()
                .filter(c -> c.getCriador().getDocumento()
                        .equals(criador.getDocumento()))
                .toList();

    }

    public List<Campanha> buscarCampanhasAtivas(){
        return campanhas.stream().filter(c -> c.isAtiva()).toList();
    }

    public List<Campanha> buscarCampanhasPorStatus(CampanhaStatus status){
        return campanhas.stream().filter(c -> c.getStatus() == status).toList();
    }

    public List<Campanha> buscarCampanhaPorTituloSemelhante(String busca){
        return campanhas.stream().filter(c -> c.getTitulo().toLowerCase(Locale.ROOT).contains(busca.toLowerCase(Locale.ROOT))).toList();
    }

    public void cancelarCampanha(String id, CriadorCampanha solicitante){

        Campanha c = buscarCampanhaPorId(id);

        verificarAutorizacao(c, solicitante);
        c.cancelar();

    }

    public void iniciarCampanha(String id, CriadorCampanha solicitante) {

        Campanha c = buscarCampanhaPorId(id);
        verificarAutorizacao(c, solicitante);
        c.iniciar();
    }

    public void encerrarCampanha(String id, CriadorCampanha solicitante) {

        Campanha c = buscarCampanhaPorId(id);
        verificarAutorizacao(c, solicitante);
        c.encerrar();
    }

    public void editarCampanha(String id, CriadorCampanha solicitante, String titulo, String motivo, LocalDate di, LocalDate df, int metaItens, BigDecimal metaMonetaria){
        Campanha campanhaEditada = buscarCampanhaPorId(id);

        verificarAutorizacao(campanhaEditada, solicitante);

        campanhaEditada.editar(titulo, motivo, di, df, metaItens, metaMonetaria);
    }

    



}
