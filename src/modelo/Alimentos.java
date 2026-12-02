package modelo;

import java.time.LocalDate;

public class Alimentos extends ItemPerecivel {
    public Alimentos(String Descricao, String nome, LocalDate validade){
        super(Descricao, nome, validade);
    }

    @Override
    public String gerarResumo() {
        return "Alimento: " + getNome() + " - " + getDescricao() + " | Validade: " + validadeFormatada();
    }
}