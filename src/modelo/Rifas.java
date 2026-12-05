package modelo;

import java.util.ArrayList;
import java.util.List;
import java.math.BigDecimal; 
import java.time.LocalDateTime;

public class Rifas extends Eventos {

    private final List<BilheteRifa> bilhetes = new ArrayList<>();

     public Rifas(String Titulo, BigDecimal metaArrecadacao, LocalDateTime dataInicio, LocalDateTime dataFim, String Causa, BigDecimal valorArrecadado) {
       super(Titulo, metaArrecadacao, dataInicio, dataFim, Causa, valorArrecadado);

    }

    public int venderBilhete(BigDecimal valor) {
        if (!isAtivo()) {
            throw new IllegalStateException("A rifa precisa estar ativa para vender bilhetes.");
        }
        if (valor == null || valor.signum() <= 0) {
            throw new IllegalArgumentException("O valor do bilhete deve ser maior que zero.");
        }
        BilheteRifa bilhete = new BilheteRifa(bilhetes.size() + 1, valor);
        bilhete.Vender();
        bilhetes.add(bilhete);
        return bilhete.getNumero();
    }

    @Override
    public BigDecimal calcularTotalArrecadado() {
        BigDecimal total = BigDecimal.ZERO;
        for (BilheteRifa bilhete : bilhetes) {
            if (bilhete.getStatusRifa() == StatusRifa.VENDIDO) {
                total = total.add(bilhete.getValor());
            }
        }
        return total;
    }
}

