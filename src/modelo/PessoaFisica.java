package modelo;

import excecao.DadosInvalidosException;

public abstract class PessoaFisica extends Usuario{
    private final String cpf;
    private static final int TAMANHO_CPF = 11;

    public PessoaFisica(String nome, String email, String cpf){
        super(nome, email);

        if(cpf == null || cpf.isBlank()) throw new DadosInvalidosException("CPF", cpf,"não pode sera vazio");
        if(cpf.length() != TAMANHO_CPF) throw new DadosInvalidosException("CPF", cpf, "deve ter " + TAMANHO_CPF + " dígitos");
        this.cpf = cpf;
    }

    @Override
    public String getDocumento(){ 
        return cpf; 
    }
}
