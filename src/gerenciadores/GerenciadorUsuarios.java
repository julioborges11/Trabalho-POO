package gerenciadores;

import excecao.DocumentoJaCadastradoException;
import modelo.Beneficiario;
import modelo.Doador;
import modelo.Donatario;
import modelo.Eventos;
import modelo.InstituicaoParceira;
import modelo.Usuario;

import java.util.ArrayList;
import java.util.List;

public class GerenciadorUsuarios  {
    private List<Usuario> usuariosCadastrados = new ArrayList<>();

    

    public boolean documentoJaCadastrado(String documento) {
        String docLimpo = documento.replaceAll("[^0-9]", "");

        for (Usuario u : usuariosCadastrados) {
            if (u.getDocumento().equals(docLimpo)) {
                return true;
            }
            
        }

        return false; 
    }
    public boolean documentoJaCadastradoParaTipo(String documento, Class<? extends Usuario> tipoConta) {
    String docLimpo = documento.replaceAll("[^0-9]", "");

    for (Usuario u : usuariosCadastrados) {
        
        if (u.getDocumento().equals(docLimpo) && tipoConta.isInstance(u)) {
            return true; 
        }
    }
    return false; 
}


    public boolean cadastrarDoador(String nome, String email, String cpf) {
    if (documentoJaCadastradoParaTipo(cpf, Doador.class)) {
        throw new DocumentoJaCadastradoException("Este CPF já possui uma conta de Doador.");
    }
    if (documentoJaCadastrado(cpf)) {
            System.out.println("Já existe uma conta de outro tipo com seu CPF, as contas serão consideradas pertencentes a mesma pessoa");
        }
    usuariosCadastrados.add(new Doador(nome, email, cpf));
    return true;
}

    public boolean cadastrarDonatario(String nome, String email, String cpf, String dadosBancarios, String pix) {
    if (documentoJaCadastradoParaTipo(cpf, Donatario.class)) {
        throw new DocumentoJaCadastradoException("Este CPF já possui uma conta de Donatário.");
    }
    if (documentoJaCadastrado(cpf)) {
            System.out.println("Já existe uma conta de outro tipo com seu CPF, as contas serão consideradas pertencentes a mesma pessoa");
        }
    usuariosCadastrados.add(new Donatario(nome, email, cpf, dadosBancarios, pix));
    return true;
    }

    
    public void cadastrarInstituicao(String nome, String email, String cnpj, String dadosBancarios, String pix, String causa) {
        if(documentoJaCadastradoParaTipo(cnpj, InstituicaoParceira.class)){
            throw new DocumentoJaCadastradoException("Este CNPJ já possui uma conta de Instituição parceira.");
        }
        usuariosCadastrados.add(new InstituicaoParceira(nome, email, cnpj, dadosBancarios, pix, causa));

    }
    
    public List<Usuario> buscarBeneficiariosPorNome(String termoBusca) {
    List<Usuario> resultado = new ArrayList<>();
    String termoLower = termoBusca.toLowerCase();

    for (Usuario u : usuariosCadastrados) {
        if (u instanceof Beneficiario) {
            if (u.getNome().toLowerCase().contains(termoLower)) {
                resultado.add(u);
            }
        }
    }

    return resultado;
}


}
