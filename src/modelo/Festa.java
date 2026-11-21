package modelo;
import java.time.LocalDateTime;
import java.math.BigDecimal; 

public class Festa extends Eventos {
    private int qtdConvidados;
    private BigDecimal valorEntrada;

    public Festa(String Titulo, BigDecimal metaArrecadacao, LocalDateTime dataInicio, LocalDateTime dataFim, int qtdConvidados,  String Causa, BigDecimal valorEntrada) {
        super(Titulo, metaArrecadacao, dataInicio, dataFim, Causa);
        this.qtdConvidados = qtdConvidados;
        this.valorEntrada = valorEntrada;
    }

    public void setQtdConvidados(int qtdConvidados){
        this.qtdConvidados = qtdConvidados;
    }

    public int getQtdConvidados(){
        return qtdConvidados;

    }
    @Override
    public BigDecimal calcularTotalArrecadado() {
        return valorEntrada.multiply(BigDecimal.valueOf(qtdConvidados));
    }

    @Override
    protected void executarRegraDeEncerramento() {
        throw new UnsupportedOperationException("Unimplemented method 'executarRegraDeEncerramento'");
    }

    
}