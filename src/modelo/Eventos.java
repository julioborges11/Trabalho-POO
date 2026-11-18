
import java.math.BigDecimal;

public abstract class Eventos implements EventosBeneficentes{
    private String Titulo;
    private BigDecimal metaArrecadacao;
    private StatusEventos status;

    public Eventos(String Titulo, BigDecimal metaArrecadacao) {
        this.Titulo = Titulo;
        this.metaArrecadacao = metaArrecadacao;
        this.status = StatusEventos.PLANEJADO;
    }

    @Override
    public void iniciar() {
        if (this.status != StatusEventos.PLANEJADO) {
            throw new IllegalStateException("Apenas eventos planejados podem ser iniciados.");
        }
        this.status = StatusEventos.ATIVO;
    }

    @Override
    public final void encerrar() {
        if (!isAtivo()) {
            throw new IllegalStateException("O evento não está ativo para ser encerrado.");
        }
        this.status = StatusEventos.ENCERRADO;
        executarRegraDeEncerramento();
    }

    @Override
    public boolean atingiuMeta() {
        return calcularTotalArrecadado().compareTo(metaArrecadacao) >= 0;
    }

    @Override
    public boolean isAtivo() {
        return this.status == StatusEventos.ATIVO;
    }

    protected abstract void executarRegraDeEncerramento();
}