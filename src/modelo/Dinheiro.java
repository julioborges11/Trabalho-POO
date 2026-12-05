package modelo;

import java.math.BigDecimal;

public class Dinheiro extends Item {
    BigDecimal Valor;

    public Dinheiro(BigDecimal Valor, String Descricao){
        if(Valor.compareTo(BigDecimal.ZERO) <= 0){
            throw new IllegalArgumentException("O valor de doação em dinheiro vivo deve ser >= 0!");
        }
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
