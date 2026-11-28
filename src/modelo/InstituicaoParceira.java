package modelo;

import excecao.DadosInvalidosException;
import excecao.DocumentoInvalidoException;

public class InstituicaoParceira extends Usuario {
    private String cnpj;

    private String dadosBancarios;
    private String pix;
    private static final int TAMANHO_CNPJ = 14; //evitar números mágicos

    public InstituicaoParceira(String nome, String email, String cnpj, String dadosBancarios, String pix){
        super(nome, email);
        if(cnpj == null || cnpj.length() != TAMANHO_CNPJ || cnpj.isEmpty()) throw new DocumentoInvalidoException("CNPJ", cnpj, "CNPJ não pode ser vazio");
        this.cnpj = cnpj;
        if(dadosBancarios == null|| dadosBancarios.isEmpty()) throw new DadosInvalidosException("Dados bancários", "Dados bancários não pode ser vazio");
        this.dadosBancarios = dadosBancarios; //para receber via TED - j
        if(pix == null|| pix.isEmpty()) throw new DadosInvalidosException("Pix", "Chave pix inválida");
        this.pix = pix; // para receber via pix - j
    }


    @Override
    public String getDocumento(){
        return cnpj;
    }

    public void setDocumento(String novoCNPJ){
         if(novoCNPJ == null || novoCNPJ.isEmpty()) throw new DocumentoInvalidoException("CNPJ", novoCNPJ, "CNPJ não pode ser vazio");
        this.cnpj = novoCNPJ; //A Instituição pode mudar de responsável - j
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
        return "ONG"; //criar mais tipos de instituições parceiras?
    }
}
