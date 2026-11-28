package modelo;

import excecao.DadosInvalidosException;

public abstract class Usuario {
    private String nome;
    private String email;

    public Usuario(String nome, String email){
        if(nome == null || nome.isEmpty()) throw new DadosInvalidosException("Nome", "Nome não pode ser vazio");

        this.nome = nome;
        this.email = email;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getNome() {
        return nome;
    }

    //não sei se realmente precisa desse setNome
    public void setNome(String nome) {
        if(nome == null || nome.isEmpty()) throw new DadosInvalidosException("Nome", "Nome não pode ser vazio");
        this.nome = nome;
    }
    //classe abstrata não precisa ser inicializada
    public abstract String getTipoUsuario();
    public abstract String getDocumento(); //forma que encontrei para separar CPF e CNPJ

    
}

