package modelo;

import excecao.DadosInvalidosException;

public class Doador extends PessoaFisica {

    public Doador(String nome, String email, String cpf){
        super(nome, email, cpf);
    }

    @Override
    public String getTipoUsuario(){
        return "Pessoa Física";
    }

}
