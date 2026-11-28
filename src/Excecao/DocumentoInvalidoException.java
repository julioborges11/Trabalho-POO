package excecao;

public class DocumentoInvalidoException extends PlataformaDoacaoException{
    private final String motivo;
    private final String tipoDocumento;
    private final String dadoInformado;

    public DocumentoInvalidoException(String tipoDocumento, String dadoInformado, String motivo){
        super(tipoDocumento + "inválido (" + motivo + ": " + dadoInformado);
        this.tipoDocumento = tipoDocumento;
        this.dadoInformado = dadoInformado;
        this.motivo = motivo;
    }

    public String getTipoDocumento(){
        return tipoDocumento;
    }

    public String getDadoInformado(){
        return dadoInformado;
    }

}
