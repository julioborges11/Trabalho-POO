package Modelo;

public class InstituicaoParceira extends Usuario {
    private String cnpj;

    public InstituicaoParceira(String nome, String email, String cnpj){
        super(nome, email);
        if(cnpj == null || cnpj.length() != 14) throw new IllegalArgumentException("cnpj inválido");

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
