package gerenciadores;

import excecao.DoacaoInexistenteException;
import excecao.PagamentoException;
import modelo.*;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class GerenciadorDoacoes {

    private final List<Doacao> doacoesCadastradas;
    private final GerenciadorPagamentos gerenciadorPagamentos;

    public GerenciadorDoacoes(GerenciadorPagamentos gerenciadorPagamentos){

        this.gerenciadorPagamentos = gerenciadorPagamentos;
        this.doacoesCadastradas = new ArrayList<>();
    }

    private boolean jaExisteDoacao(String id){
        return doacoesCadastradas.stream().anyMatch(d -> d.getId().equals(id));
    }

    private String gerarId(){
        String id;
        do{
            id = UUID.randomUUID().toString();
        }
        while(jaExisteDoacao(id));

        return id;
    }

    private void validarDoacao(Campanha c, Doador d){

        if(c == null || d == null){
            throw new IllegalArgumentException("Campanha ou doador inválido!");
        }

        if(!c.isAtiva()){
            throw new IllegalStateException("Esta campanha não está ativa!");
        }
    }

    private void cadastrarDoacao(Doacao doacao){
        doacao.getCampanha().addDoacao(doacao);
        doacoesCadastradas.add(doacao);
    }


    public List<Doacao> listarDoacoes(){
        return List.copyOf(doacoesCadastradas);
    }

    public List<Doacao> listarDoacoesPorDoador(Doador doador){
        return doacoesCadastradas.stream().filter(d -> d.getDoador().getDocumento().equals(doador.getDocumento())).toList();
    }

    public Doacao buscarDoacaoPorId(String id){
        for(Doacao d : doacoesCadastradas){
            if(d.getId().equals(id))
                return d;
        }
        throw new DoacaoInexistenteException("Doação de id: " + id + " não existe ou não foi cadastrada!");
    }

    public void realizarDoacao(Campanha c, Doador d, FormaPagamento formaPagamento, BigDecimal valor){

        validarDoacao(c, d);

        String id = gerarId();

        DoacaoMonetaria novaDoacao = new DoacaoMonetaria(id, d, c, valor, formaPagamento);

        if(gerenciadorPagamentos.processarPagamento(novaDoacao)){

            cadastrarDoacao(novaDoacao);
        }
        else{
            throw new PagamentoException("Não foi possível realizar o pagamento!");
        }

    }

    public <T extends Item> void realizarDoacao(Campanha c, Doador d, T item){

        validarDoacao(c, d);

        if(item == null){
            throw new IllegalArgumentException("O item não pode ser NULO!");
        }

        DoacaoItem<T> doacao = new DoacaoItem<>(gerarId(), d, c, item);

        cadastrarDoacao(doacao);
    }

}
