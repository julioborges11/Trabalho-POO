package modelo;

import java.time.LocalDate;

public class Remedio extends ItemPerecivel {
    public Remedio(String Descricao, String nome, LocalDate validade) {
        super(Descricao, nome, validade);
    }

    @Override
    public String gerarResumo() {
        return "Remédio: " + getNome() + " - " + getDescricao() + " | Validade: " + validadeFormatada();
    }
}

