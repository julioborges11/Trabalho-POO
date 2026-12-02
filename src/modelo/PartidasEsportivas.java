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
    private List<ItemDoacao> entradas;


    public PartidasEsportivas(String Titulo, BigDecimal metaArrecadacao, LocalDateTime dataInicio, LocalDateTime dataFim, String Esporte,  String Causa, String time1, String time2, BigDecimal valorIngresso) {
        super(Titulo, metaArrecadacao, dataInicio, dataFim, Causa);
        this.Esporte = Esporte;
        this.time1 = time1;
        this.time2 = time2;
        this.valorIngresso = valorIngresso;
        this.entradas = new ArrayList<>();
    }


    @Override
    public BigDecimal calcularTotalArrecadado() {
        return null;
    }

    @Override
    protected void executarRegraDeEncerramento() {
        throw new UnsupportedOperationException("Unimplemented method 'executarRegraDeEncerramento'");
    }
    public void registrarEntrada(ItemDoacao item) {
        this.entradas.add(item);
    }

    public List<ItemDoacao> getEntradas() {
        return new ArrayList<>(this.entradas);
    }
}


