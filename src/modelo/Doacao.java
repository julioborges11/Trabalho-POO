package modelo;

public abstract class Doacao {
    private final String id;
    private final Doador doador;
    private final Campanha campanha; //doacoes direcionadas a campanhas -f

    public Doacao(String id, Doador doador, Campanha campanha){
        this.id = id;
        this.doador = doador;
        this.campanha = campanha;
    }

    public abstract String getDetalhesDoacao();

    public String getId(){
        return id;
    }

    public Doador getDoador(){
        return doador;
    }

    public Campanha getCampanha(){
        return this.campanha;
    }

    public abstract TipoDoacao getTipo();

}
