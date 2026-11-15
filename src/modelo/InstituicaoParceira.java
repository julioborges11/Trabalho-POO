package modelo;

public class InstituicaoParceira extends Usuario {
    private String cnpj;
    private static final int TAMANHO_CNPJ = 14; //evitar números mágicos

    public InstituicaoParceira(String nome, String email, String cnpj){
        super(nome, email);
        if(cnpj == null || cnpj.length() != TAMANHO_CNPJ || cnpj.isEmpty()) throw new IllegalArgumentException("cnpj inválido");

        this.cnpj = cnpj;
    }

    @Override
    public String getDocumento(){
        return cnpj;
    }

    @Override
    public String getTipoUsuario(){
        return "ONG"; //criar mais tipos de instituições parceiras?
    }
}
