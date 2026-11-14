package modelo;

public class DoacaoMonetaria extends Doacao{
    private String formaPagamento;
    private double valor;

    public DoacaoMonetaria(String id, Doador doador, InstituicaoParceira instituicao,
                           double valor, String formaPagamento){
        super(id, doador, instituicao);
        this.valor = valor;
        this.formaPagamento = formaPagamento;
    }

    @Override
    public double valorDoacao(){
        return valor;
    }

    @Override
    public String getDetalhesDoacao(){
        return "Doação monetária de R$ " + valor + " realizada via " + formaPagamento;
    }
}
