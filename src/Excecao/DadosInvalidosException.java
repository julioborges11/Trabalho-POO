package excecao;

public class DadosInvalidosException extends PlataformaDoacaoException{
    private final String campo;
    public DadosInvalidosException (String campo, String motivo) {
        super("campo " + campo + " inválido; " + motivo );
        this.campo = campo;
    }

    public String getCampo(){
        return campo;
    }
}
