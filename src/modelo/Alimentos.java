package modelo;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class Alimentos extends ItemDoacao {
    
    String nome;
    LocalDate validade;


    public Alimentos(String Descricao, String nome, LocalDate validade){
        super(Descricao);
        this.nome = nome;
        this.validade = validade;
    }
    public boolean estaValido() {
        LocalDate hoje = LocalDate.now();
        return !this.validade.isBefore(hoje); 
    }

    public LocalDate getValidade() {
        return validade;
    }
    @Override
    public String gerarResumo() {
        DateTimeFormatter formatoBR = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        return "Alimento: " + getDescricao() + " | Validade: " + validade.format(formatoBR);
    }
}