package modelo;

import java.math.BigDecimal;

import excecao.ValorDoacaoInvalidoException;

public class DoacaoMonetaria extends Doacao{
    private final FormaPagamento formaPagamento;
    private final BigDecimal valor;
    public static final BigDecimal VALOR_MINIMO = BigDecimal.valueOf(5);

    public DoacaoMonetaria(String id, Doador doador, Campanha campanha,
                           BigDecimal valor, FormaPagamento formaPagamento){
        super(id, doador, campanha);
        if(valor == null || valor.compareTo(VALOR_MINIMO) < 0) throw new ValorDoacaoInvalidoException(valor, VALOR_MINIMO);
        this.valor = valor;
        this.formaPagamento = formaPagamento;
    }

    public BigDecimal valorDoacao(){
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

    public FormaPagamento getFormaPagamento(){
        return formaPagamento;
    }
}
