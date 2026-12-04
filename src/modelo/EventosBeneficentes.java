package modelo;
import java.math.BigDecimal;
import java.time.LocalDateTime;


public interface EventosBeneficentes {

    void iniciar(); // para iniciar o evento no sistema
    void encerrar(); // encerra o evento
    void cancelar(); // cancelamento do evento
    BigDecimal calcularTotalArrecadado();
    BigDecimal getMetaArrecadacao(); 
    boolean isAtivo();
    StatusEventos getStatusEvento();
    boolean atingiuMeta();
    LocalDateTime getDataInicio(); // Data de inicio
    LocalDateTime getDataFim();
    String getTitulo();
    void setDataInicio(LocalDateTime dataInicio);
    void setDataFim(LocalDateTime dataFim);
    public void setTitulo(String titulo);
    int getId();
    

}