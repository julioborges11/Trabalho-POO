package modelo;

import java.math.BigDecimal;

public class Dinheiro extends Item {
    BigDecimal Valor;

    public Dinheiro(BigDecimal Valor, String Descricao){
        super(Descricao);
        this.Valor = Valor;
    }
    public BigDecimal getValor(){
        return Valor;
    }
    @Override
    public String gerarResumo() {
        return "Valor da doação: " + getValor() +  " | " + getDescricao()  ;
    }
}
