package modelo;

import excecao.DadosInvalidosException;
import excecao.DocumentoInvalidoException;

public class Donatario extends Usuario{
    private String cpf;
    private String dadosBancarios;
    private String pix;
    private static final int TAMANHO_CPF = 11;

    

    public Donatario(String nome, String email, String cpf, String dadosBancarios, String pix){
        super(nome, email);
        if(cpf == null || cpf.length() != TAMANHO_CPF || cpf.isEmpty()) throw new DocumentoInvalidoException("CPF", cpf, "cpf não pode ser vazio");
        this.cpf = cpf;
        if(dadosBancarios == null|| dadosBancarios.isEmpty()) throw new DadosInvalidosException("Dados bancários", "Dados bancários não podem ser vazios");
        this.dadosBancarios = dadosBancarios; //para receber via TED - j
        if(pix == null|| pix.isEmpty()) throw new DadosInvalidosException("Pix", "Chave pix inválida");
        this.pix = pix; // para receber via pix - j
    }

    @Override
    public String getDocumento(){
        return cpf;
    }

    public String getPix(){
        return pix;
    }

    public void setPix(String pix){
        this.pix = pix; // Pode mudar - j
    }
    public String getDadosBancarios(){
        return dadosBancarios;
    }

    public void setDadosBancarios(String dadosBancarios){
        this.dadosBancarios = dadosBancarios; // pode mudar, se mudar de banco - j
    }

    @Override
    public String getTipoUsuario(){
        return "Donatario (Pessoa solicitante)";
    }

    

}