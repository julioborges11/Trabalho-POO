package Modelo;

public class Doador extends Usuario {
    private String cpf;

    public Doador(String nome, String email, String cpf){
        super(nome, email);
        if(cpf == null || cpf.isEmpty()) throw new IllegalArgumentException("CPF inválido");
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
