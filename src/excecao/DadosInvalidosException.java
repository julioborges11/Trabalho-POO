package excecao;

public class DadosInvalidosException extends PlataformaDoacaoException{
    private final String campo;
    private final String valorInformado;
    private final String motivo;

    public DadosInvalidosException(String campo, String valorInformado, String motivo){
        super("Campo '" + campo + "' inválido (" + motivo + "): " + valorInformado);
        this.campo = campo;
        this.valorInformado = valorInformado;
        this.motivo = motivo;
    }

    public DadosInvalidosException (String campo, String motivo) {
        this(campo, null, motivo);
    }

    public String getCampo(){
        return campo;
    }

    public String getMotivo() { return motivo; }

    public String getValorInformado() { return valorInformado; }
}
