package modelo;

import excecao.DadosInvalidosException;

public class Doador extends Usuario {
    private String cpf;
    private static final int TAMANHO_CPF = 11;

    public Doador(String nome, String email, String cpf){
        super(nome, email);
        if(cpf == null || cpf.isBlank()) throw new DadosInvalidosException("CPF", cpf,"cpf não pode sera vazio");
        if(cpf.length() != TAMANHO_CPF) throw new DadosInvalidosException("CPF", cpf, "deve ter " + TAMANHO_CPF + " dígitos");
        this.cpf = cpf;
    }

    //implementação do método abstrato da classe mãe
    @Override
    public String getDocumento(){
        return cpf;
    }

    @Override
    public String getTipoUsuario(){
        return "Pessoa Física";
    }

}
