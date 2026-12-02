package modelo;

import contrato.CriadorCampanha;
import excecao.DadosInvalidosException;

public class Donatario extends PessoaFisica implements CriadorCampanha, Beneficiario{
    private String dadosBancarios;
    private String pix;

    public Donatario(String nome, String email, String cpf, String dadosBancarios, String pix){
        super(nome, email, cpf);
        if(dadosBancarios == null|| dadosBancarios.isEmpty()) throw new DadosInvalidosException("Dados bancários", "Dados bancários não podem ser vazios");
        this.dadosBancarios = dadosBancarios; //para receber via TED - j
        if(pix == null|| pix.isEmpty()) throw new DadosInvalidosException("Pix", "Chave pix inválida");
        this.pix = pix; // para receber via pix - j
    }

    @Override
    public String getPix(){
        return pix;
    }

    public void setPix(String pix){
        this.pix = pix; // Pode mudar - j
    }

    @Override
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