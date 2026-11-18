public interface EventosBeneficentes {
    void iniciar(); // para iniciar o evento no sistema
    void encerrar(); // encerra o evento
    void cancelar(); // cancelamento do evento
    float calcularTotalArrecadado();
    float getMetaArrecadacao(); 
    boolean isAtivo();
    
    boolean atingiuMeta();
    String getDataInicio(); // Data de inicio
    String getDataFim();

}