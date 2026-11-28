package modelo;

import excecao.ValorDoacaoInvalidoException;

public class DoacaoMonetaria extends Doacao{
    public enum FormaPagamento{PIX, BOLETO, CARTAO_CREDITO, CARTAO_DEBITO} //formas de pagamento aceitas
    private final FormaPagamento formaPagamento;
    private final double valor;
    public static final int VALOR_MINIMO = 5;

    public DoacaoMonetaria(String id, Doador doador, Campanha campanha,
                           double valor, FormaPagamento formaPagamento){
        super(id, doador, campanha);
        if(valor < VALOR_MINIMO) throw new ValorDoacaoInvalidoException(valor, VALOR_MINIMO);
        this.valor = valor;
        this.formaPagamento = formaPagamento;
    }

    public double valorDoacao(){
        return valor;
    }

    @Override
    public String getDetalhesDoacao(){
        return "Doação monetária de R$ " + valor + " realizada via " + formaPagamento;
    }

    @Override
    public TipoDoacao getTipo(){
        return TipoDoacao.MONETARIA;
    }
}
