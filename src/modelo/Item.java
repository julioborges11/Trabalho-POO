package modelo;

public abstract class Item {
    private String descricao;
    private String resumo;

    public Item(String descricao) {
        this.descricao = descricao;
    }
    public String getDescricao() {
        return descricao;
    }
   public abstract String gerarResumo();
}