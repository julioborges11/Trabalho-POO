package excecao;

public class ValorDoacaoInvalidoException extends PlataformaDoacaoException {
    private final double valorInformado;
    private final double valorMinimo;

    public ValorDoacaoInvalidoException(double valorInformado, double valorMinimo){
        super("Valor R$ " + valorInformado + " inválido. Mìnimo permitido: R$ " + valorMinimo);
        this.valorInformado = valorInformado;
        this.valorMinimo = valorMinimo;
    }

    public double getValorInformado(){
        return valorInformado;
    }

    public double getValorMinimo(){
        return valorMinimo;
    }
}
