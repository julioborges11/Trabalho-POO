package modelo;

public abstract class Doacao {
    private final String id;
    private final Doador doador;
    private final InstituicaoParceira instituicao;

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

    public Doador getDoador(){
        return doador;
    }

    public InstituicaoParceira getInstituicao(){
        return instituicao;
    }

}
