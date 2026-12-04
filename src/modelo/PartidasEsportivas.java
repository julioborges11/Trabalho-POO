package modelo;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class PartidasEsportivas extends Eventos {
    private BigDecimal valorIngresso;
    private String Esporte;
    private String time1;
    private String time2;
    private int Publico;
    private List<Item> entradas;


    public PartidasEsportivas(String Titulo, BigDecimal metaArrecadacao, LocalDateTime dataInicio, LocalDateTime dataFim, String Esporte,  String Causa, BigDecimal valorArrecadado, String time1, String time2, BigDecimal valorIngresso) {
        super(Titulo, metaArrecadacao, dataInicio, dataFim, Causa, valorArrecadado);
        this.Esporte = Esporte;
        this.time1 = time1;
        this.time2 = time2;
        this.valorIngresso = valorIngresso;
        this.entradas = new ArrayList<>();
    }



    @Override
protected void executarRegraDeEncerramento() {
    setValorArrecadado(calcularTotalArrecadado());
}

    @Override
    public BigDecimal calcularTotalArrecadado() {
        BigDecimal total = BigDecimal.ZERO;

    
    for (Item item : this.entradas) {
        if (item instanceof Dinheiro) {
            Dinheiro d = (Dinheiro) item;
            total = total.add(d.getValor());
        }
    }

    if (this.valorIngresso.compareTo(BigDecimal.ZERO) > 0 && this.Publico > 0) {
        BigDecimal bilheteria = valorIngresso.multiply(BigDecimal.valueOf(this.Publico));
        total = total.add(bilheteria);
    }

    return total;
}

    @Override
    public void encerrar() {
        super.encerrar();
        
        if (getStatusEvento() == StatusEventos.ENCERRADO) {
            setValorArrecadado(calcularTotalArrecadado());
        }
    }

    public void registrarEntrada(Item item) {
    if (item != null) {
        this.entradas.add(item);
        this.Publico++;
    }
}

    public List<Item> getEntradas() {
        return new ArrayList<>(this.entradas);
    }


    
}


