package gerenciadores;

import excecao.DoacaoInexistenteException;
import modelo.*;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class GerenciadorDoacoes {

    private List<Doacao> doacoesCadastradas;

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
            throw new IllegalArgumentException(
                    "Campanha ou doador inválido!");
        }

        if(!c.isAtiva()){
            throw new IllegalStateException(
                    "Esta campanha não está ativa!");
        }
    }

    private void cadastrarDoacao(Doacao doacao){
        doacao.getCampanha().addDoacao(doacao);
        doacoesCadastradas.add(doacao);
    }

    public GerenciadorDoacoes(){
        doacoesCadastradas = new ArrayList<>();
    }

    public List<Doacao> listarDoacoes(){
        return doacoesCadastradas;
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

    public void realizarDoacao(Campanha c, Doador d, FormaPagamento formaPagamento, double valor){

        validarDoacao(c, d);

        String id = gerarId();

        Doacao novaDoacao = new DoacaoMonetaria(id, d, c, valor, formaPagamento);

        //implementar formas de pagamento

    }

}
