package contrato;

public interface CriadorCampanha {

    public String getDocumento();

    public String getNome();
    //apenas usuarios que podem criar campanhas implementam (donatarios e instituições parceiras)
    //usei como interface de contrato em GerenciadorCampanhas
}
