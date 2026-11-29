package modelo;

import java.math.BigDecimal; 

public class BilheteRifa {
    private int numero;
    private BigDecimal valor;
    private StatusRifa status;

    public BilheteRifa(int numero, BigDecimal valor){
        this.numero = numero;
        this.valor = valor;
        this.status = StatusRifa.DISPONIVEL;
    }

    public int getNumero(){
        return numero;
    }

    public void setNumero (int numero){
        this.numero = numero;
    }
    
    public BigDecimal getValor(){
        return valor;
    }
    public StatusRifa getStatusRifa(){
        return status;
    }

    

    public final int Vender() {
        if (status.equals(StatusRifa.DISPONIVEL)) {
            this.status = StatusRifa.VENDIDO;
        } else {
            System.out.println("O bilhete já foi vendido");
        }
        System.out.println("Seu numero é: ");
        return numero;
    }


}
