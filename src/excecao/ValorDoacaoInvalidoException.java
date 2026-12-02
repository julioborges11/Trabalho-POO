package excecao;

import java.math.BigDecimal;

public class ValorDoacaoInvalidoException extends PlataformaDoacaoException {
    private final BigDecimal valorInformado;
    private final BigDecimal valorMinimo;

    public ValorDoacaoInvalidoException(BigDecimal valorInformado, BigDecimal valorMinimo){
        super("Valor R$ " + valorInformado + " inválido. Mìnimo permitido: R$ " + valorMinimo);
        this.valorInformado = valorInformado;
        this.valorMinimo = valorMinimo;
    }

    public BigDecimal getValorInformado(){
        return valorInformado;
    }

    public BigDecimal getValorMinimo(){
        return valorMinimo;
    }
}
