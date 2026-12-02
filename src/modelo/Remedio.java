package modelo;

import java.time.LocalDate;

<<<<<<< HEAD
public class Remedio extends ItemPerecivel{
    
    String nome;
    LocalDate validade;


    public Remedio(String Descricao, String nome, LocalDate validade){
        super(Descricao);
        this.nome = nome;
        this.validade = validade;
    }
    public boolean estaValido() {
        LocalDate hoje = LocalDate.now();
        return !this.validade.isBefore(hoje); 
=======
public class Remedio extends ItemPerecivel {
    public Remedio(String Descricao, String nome, LocalDate validade) {
        super(Descricao, nome, validade);
>>>>>>> eb20f04f992899f5fcb6f360f77c9f59af22697f
    }

    @Override
    public String gerarResumo() {
        return "Remédio: " + getNome() + " - " + getDescricao() + " | Validade: " + validadeFormatada();
    }
}

