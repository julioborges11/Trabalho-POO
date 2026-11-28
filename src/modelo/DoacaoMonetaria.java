package modelo;

import excecao.ValorDoacaoInvalido;

public class DoacaoMonetaria extends Doacao{
    private enum FormaPagamento{PIX, BOLETO, CARTAO_CREDITO, CARTAO_DEBITO} //formas de pagamento aceitas
    private final FormaPagamento formaPagamento;
    private final double valor;

    public DoacaoMonetaria(String id, Doador doador, InstituicaoParceira instituicao,
                           double valor, FormaPagamento formaPagamento){
        super(id, doador, instituicao);
        if(valor <= 0) throw new ValorDoacaoInvalido(valor, 10);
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
