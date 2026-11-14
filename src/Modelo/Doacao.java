package Modelo;

public abstract class Doacao {
    private String id;
    private Doador doador;
    private InstituicaoParceira instituicao;

    public Doacao(String id, Doador doador, InstituicaoParceira instituicao){
        this.id = id;
        this.doador = doador;
        this.instituicao = instituicao;
    }

    public abstract double valorDoacao();
    public abstract String getDetalhesDoacao();

    public String getId(){
        return id;
    }

    public void setId(String id){
        this.id = id;
    }

    public Doador getDoador(){
        return doador;
    }

    public void setDoador(Doador doador){
        this.doador = doador;
    }

    public InstituicaoParceira getInstituicao(InstituicaoParceira instituicao){
        return instituicao;
    }

    public void setInstituicao(InstituicaoParceira instituicao){
        this.instituicao = instituicao;
    }
}
