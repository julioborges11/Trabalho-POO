package modelo;

public abstract class ItemDoacao {
    private String descricao;
    private String resumo;

    public ItemDoacao(String descricao) {
        this.descricao = descricao;
        this.resumo = resumo;
    }
    public String getDescricao() {
        return descricao;
    }
   public abstract String gerarResumo();
}