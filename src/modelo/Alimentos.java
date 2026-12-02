package modelo;

import java.time.LocalDate;
<<<<<<< HEAD
import java.time.format.DateTimeFormatter;

public class Alimentos extends ItemPerecivel {
    
    String nome;
    LocalDate validade;

=======
>>>>>>> eb20f04f992899f5fcb6f360f77c9f59af22697f

public class Alimentos extends ItemPerecivel {
    public Alimentos(String Descricao, String nome, LocalDate validade){
        super(Descricao, nome, validade);
    }

    @Override
    public String gerarResumo() {
        return "Alimento: " + getNome() + " - " + getDescricao() + " | Validade: " + validadeFormatada();
    }
}