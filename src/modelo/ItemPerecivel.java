package modelo;

import excecao.DadosInvalidosException;
import excecao.ItemVencidoException;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public abstract class ItemPerecivel extends ItemDoacao {
    DateTimeFormatter formatoBR = DateTimeFormatter.ofPattern("dd/MM/yyyy");
    private final String nome;
    private final LocalDate validade;

    public ItemPerecivel(String Descricao, String nome, LocalDate validade) {
        super(Descricao);
        if (nome == null || nome.isBlank()) throw new DadosInvalidosException("Nome", "não pode ser vazio");
        this.nome = nome;
        if (validade == null) throw new DadosInvalidosException("Validade", "não pode ser nula");
        if (validade.isBefore(LocalDate.now())) throw new ItemVencidoException(nome, validade);
        this.validade = validade;
    }

    public boolean estaValido() {
        LocalDate hoje = LocalDate.now();
        return !this.validade.isBefore(hoje);
    }

    public LocalDate getValidade() { return validade; }
    public String getNome() { return nome; }
    public String validadeFormatada() { return validade.format(formatoBR);}



}
