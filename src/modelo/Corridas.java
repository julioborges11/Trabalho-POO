package modelo;
import java.time.LocalDateTime;
import java.math.BigDecimal; 

public class Corridas extends Eventos {
    private int qtdCorredores;
    private BigDecimal valorEntrada;
    private float Distancia;

    public Corridas(String Titulo, BigDecimal metaArrecadacao, LocalDateTime dataInicio, LocalDateTime dataFim, int qtdCorredores,  String Causa, BigDecimal valorEntrada, BigDecimal valorArrecadado, float Distancia) {
        super(Titulo, metaArrecadacao, dataInicio, dataFim, Causa, valorArrecadado);
        this.qtdCorredores = qtdCorredores;
        this.valorEntrada = valorEntrada;
        this.Distancia = Distancia;
    }

    public void setQtdCorredores(int qtdCorredores){
        this.qtdCorredores = qtdCorredores;
    }

    public int getQtdCorredores(){
        return qtdCorredores;

    }

    public void setDistancia(float Distancia){
        this.Distancia = Distancia;
    }

    public float Distancia(){
        return Distancia;

    }
    @Override
    public BigDecimal calcularTotalArrecadado() {
        return valorEntrada.multiply(BigDecimal.valueOf(qtdCorredores));
    }

    @Override
    public void encerrar() {
        super.encerrar();
        
        if (getStatusEvento() == StatusEventos.ENCERRADO) {
            setValorArrecadado(calcularTotalArrecadado());
        }
    }

    @Override
    protected void executarRegraDeEncerramento() {
        throw new UnsupportedOperationException("Unimplemented method 'executarRegraDeEncerramento'");
    }

    
}