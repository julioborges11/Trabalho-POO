package modelo;

import java.math.BigDecimal;

public class Vestuario extends Item {
    String tipo;
    String tamanho;

    public Vestuario(BigDecimal Valor, String Descricao, String tipo, String tamanho){
        super(Descricao);
        this.tipo = tipo;
        this.tamanho = tamanho;
    }
    public String getTipo(){
        return tipo;
    }
    public String getTamanho(){
        return tamanho;
    }
    @Override
    public String gerarResumo() {
        return "Tipo de roupa: " + getTipo() +  " | Tamanho: " + getTamanho() + " | " + getDescricao()  ;
    }
}