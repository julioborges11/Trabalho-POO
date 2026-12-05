package modelo;
import java.math.BigDecimal;
import java.time.LocalDateTime;

public abstract class Eventos implements EventosBeneficentes{
    private static int contaId = 1;

    private String Titulo;
    private BigDecimal metaArrecadacao;
    private LocalDateTime dataInicio;
    private LocalDateTime dataFim;
    private StatusEventos status;
    private String Causa;
    private BigDecimal valorArrecadado;
    private int id;




    public Eventos(String Titulo, BigDecimal metaArrecadacao, LocalDateTime dataInicio, LocalDateTime dataFim, String Causa, BigDecimal valorArrecadado) {
        if (dataFim.isBefore(dataInicio)) {
            throw new IllegalArgumentException("A data de fim não pode ser anterior à data de início.");
        }
        this.Titulo = Titulo;
        this.metaArrecadacao = metaArrecadacao;
        this.dataInicio = dataInicio;
        this.dataFim = dataFim;
        this.status = StatusEventos.PLANEJADO;
        this.Causa = Causa;
        this.valorArrecadado = valorArrecadado;
        this.id = contaId++;
    }
    

    public boolean estaDentroDoPrazo() {
        LocalDateTime agora = LocalDateTime.now();
        return !agora.isBefore(dataInicio) && !agora.isAfter(dataFim);
    }

    @Override 

    public StatusEventos getStatusEvento(){
        return status;
    }

    @Override
    public void iniciar() {
        if (this.status != StatusEventos.PLANEJADO) {
            throw new IllegalStateException("Apenas eventos planejados podem ser iniciados.");
        }
        this.status = StatusEventos.ATIVO;
    }

    @Override
    public void encerrar() {
        if (!isAtivo()) {
            throw new IllegalStateException("O evento não está ativo para ser encerrado.");
        }

        this.valorArrecadado = calcularTotalArrecadado();
        this.status = StatusEventos.ENCERRADO;
    }


    @Override
    public boolean atingiuMeta() {
        if (status == StatusEventos.ENCERRADO) {
            return valorArrecadado.compareTo(metaArrecadacao) >= 0;
        }
        return calcularTotalArrecadado().compareTo(metaArrecadacao) >= 0;
    }

    @Override
    public boolean isAtivo() {
        return this.status == StatusEventos.ATIVO;
    }

    @Override 

    public LocalDateTime getDataInicio(){
        return dataInicio;
    }

    @Override 

    public LocalDateTime getDataFim(){
        return dataFim;
    }

    @Override
    public BigDecimal getMetaArrecadacao(){
        return metaArrecadacao;
    }

    @Override
    public void cancelar(){
        if (status != StatusEventos.PLANEJADO && status != StatusEventos.ATIVO) {
            throw new IllegalStateException("Só é possível cancelar um evento planejado ou ativo.");
        }
        this.status = StatusEventos.CANCELADO;
    }
    @Override
    public int getId(){
        return id;
    }

    @Override

    public void setDataFim(LocalDateTime dataFim){
        if(dataFim.isBefore(this.dataInicio)){
            throw new IllegalArgumentException("A data de inicio deve ser <= data de encerramento");
        }
        this.dataFim = dataFim;
    }

    @Override

    public void setDataInicio(LocalDateTime dataInicio){
        if(dataInicio.isAfter(this.dataFim)){
            throw new IllegalArgumentException("A data de encerramento deve ser >= data de inicio");
        }
        this.dataInicio = dataInicio;
    }

    @Override

    public void setTitulo(String Titulo){
        this.Titulo = Titulo;
    }

    @Override

    public String getTitulo(){
        return Titulo;
    }

}