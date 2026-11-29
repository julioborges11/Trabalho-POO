package excecao;

public class CampanhaException extends PlataformaCampanhaException{
    public enum Motivo{
        ENCERRADA("Campanha encerrada"),
        CANCELADA("Campanha cancelada"),
        META_ATINGIDA("A campanha já atingiu a meta");

        private final String descricao;

        Motivo(String descricao){
            this.descricao = descricao;
        }

        public String getDescricao(){
            return descricao;
        }
    }
    private final String nomeCampanha;
    private final Motivo motivo;
    private String mensagem;

    public CampanhaException(String nomeCampanha, Motivo motivo){
        super(motivo.getDescricao() + ": " + nomeCampanha);
        this.nomeCampanha = nomeCampanha;
        this.motivo = motivo;
    }

    public Motivo getMotivo() {
        return motivo;
    }

    public String getNomeCampanha() {
        return nomeCampanha;
    }
}
