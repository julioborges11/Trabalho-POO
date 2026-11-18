import java.math.BigDecimal;

public interface EventosBeneficentes {
    void iniciar(); // para iniciar o evento no sistema
    void encerrar(); // encerra o evento
    void cancelar(); // cancelamento do evento
    BigDecimal calcularTotalArrecadado();
    BigDecimal getMetaArrecadacao(); 
    boolean isAtivo();
    boolean atingiuMeta();
    String getDataInicio(); // Data de inicio
    String getDataFim();

}