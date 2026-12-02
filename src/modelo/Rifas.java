package modelo;

import java.util.ArrayList;
import java.util.List;
import java.math.BigDecimal; 
import java.time.LocalDateTime;

public class Rifas extends Eventos {

     private List<BilheteRifa> BilheteDaRifa; 

     public Rifas(String Titulo, BigDecimal metaArrecadacao, LocalDateTime dataInicio, LocalDateTime dataFim, String Causa, BigDecimal valorArrecadado) {
       super(Titulo, metaArrecadacao, dataInicio, dataFim, Causa, valorArrecadado);

       this.BilheteDaRifa = new ArrayList<>();
    }

    

    @Override
    protected void executarRegraDeEncerramento() {
        throw new UnsupportedOperationException("Unimplemented method 'executarRegraDeEncerramento'");
    }



    @Override
    public BigDecimal calcularTotalArrecadado() {
        BigDecimal total = BigDecimal.ZERO;
        for (BilheteRifa bilhete : this.BilheteDaRifa) {
            if (bilhete.getStatusRifa() == StatusRifa.VENDIDO) {
                total = total.add(bilhete.getValor());
            }
        }
        return total;
    }
}

