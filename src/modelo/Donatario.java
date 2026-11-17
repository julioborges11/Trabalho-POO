package modelo;

public class Donatario extends Usuario{
    private String cpf;
    private String dadosBancarios;
    private String pix;
    private static final int TAMANHO_CPF = 11;

    

    public Donatario(String nome, String email, String cpf, String dadosBancarios, String pix){
        super(nome, email);
        if(cpf == null || cnpj.length() != TAMANHO_CPF || cpf.isEmpty()) throw new IllegalArgumentException("cpf inválido");
        this.cpf = cpf;
        if(dadosBancarios == null|| dadosBancarios.isEmpty()) throw new IllegalArgumentException("Dados inválidos");
        this.dadosBancarios = dadosBancarios; //para receber via TED - j
        if(pix == null|| pix.isEmpty()) throw new IllegalArgumentException("Pix inválido");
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