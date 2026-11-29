package modelo;

import excecao.DadosInvalidosException;

public abstract class Usuario {
    private String nome;
    private String email;

    public Usuario(String nome, String email){
        if(nome == null || nome.isEmpty()) throw new DadosInvalidosException("Nome", "não pode ser vazio");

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

    public void setNome(String nome) {
        if(nome == null || nome.isEmpty()) throw new DadosInvalidosException("Nome", "não pode ser vazio");
        this.nome = nome;
    }

    public abstract String getTipoUsuario();
    public abstract String getDocumento();

    
}

