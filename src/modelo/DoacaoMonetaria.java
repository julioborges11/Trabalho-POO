package modelo;

import excecao.ValorDoacaoInvalido;

import java.math.BigDecimal;

public class DoacaoMonetaria extends Doacao{
    private enum FormaPagamento{PIX, BOLETO, CARTAO_CREDITO, CARTAO_DEBITO} //formas de pagamento aceitas
    private final FormaPagamento formaPagamento;
    private final double valor;

    public DoacaoMonetaria(String id, Doador doador, Campanha campanha,
                           double valor, FormaPagamento formaPagamento){
        super(id, doador, campanha);
        if(valor < 0) throw new ValorDoacaoInvalido(valor, 10);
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
