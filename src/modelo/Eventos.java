package modelo;

public abstract class Eventos implements EventosBeneficentes{
    private String Titulo;
    private BigDecimal metaArrecadacao;
    private StatusEventos status;

    public Evento(String Titulo, BigDecimal metaArrecadacao) {
        this.Titulo = Titulo;
        this.metaArrecadacao = metaArrecadacao;
        this.status = StatusEvento.PLANEJADO;
    }

    @Override
    public void iniciar() {
        if (this.status != StatusEvento.PLANEJADO) {
            throw new IllegalStateException("Apenas eventos planejados podem ser iniciados.");
        }
        this.status = StatusEvento.ATIVO;
    }

    @Override
    public final void encerrar() {
        if (!isAtivo()) {
            throw new IllegalStateException("O evento não está ativo para ser encerrado.");
        }
        this.status = StatusEvento.ENCERRADO;
        executarRegraDeEncerramento();
    }

    @Override
    public boolean atingiuMeta() {
        return calcularTotalArrecadado().compareTo(metaArrecadacao) >= 0;
    }

    @Override
    public boolean isAtivo() {
        return this.status == StatusEvento.ATIVO;
    }

    protected abstract void executarRegraDeEncerramento();
}