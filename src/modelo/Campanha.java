package modelo;

import java.time.LocalDateTime;

public class Campanha {

    private String titulo;
    private String motivo;
    private LocalDateTime dataInicio;
    private LocalDateTime dataFim;

    public Campanha(String titulo, LocalDateTime dataInicio, LocalDateTime dataFim, String motivo) {
        if (dataFim.isBefore(dataInicio)) {
            throw new IllegalArgumentException("A data de fim não pode ser anterior à data de início.");
        }
        if (titulo == null || titulo.isBlank() || motivo == null || motivo.isBlank()) {
            throw new IllegalArgumentException("Não deixe o motivo ou o título vazios.");
        }
        this.titulo = titulo;
        this.dataInicio = dataInicio;
        this.dataFim = dataFim;
        this.motivo = motivo;
    }

    public String getTitulo() {
        return titulo;
    }

    public String getMotivo() {
        return motivo;
    }

    public void setMotivo(String motivo) {
        if (motivo == null || motivo.isBlank()) {
            throw new IllegalArgumentException("Não deixe o motivo vazio.");
        }
        this.motivo = motivo;
    }

    public LocalDateTime getDataInicio() {
        return dataInicio;
    }

    public LocalDateTime getDataFim() {
        return dataFim;
    }
}
