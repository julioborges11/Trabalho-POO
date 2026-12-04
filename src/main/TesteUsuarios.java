package main;

import excecao.DocumentoJaCadastradoException;
import gerenciadores.GerenciadorUsuarios;
import modelo.Doador;
import modelo.Donatario;
import modelo.InstituicaoParceira;

public class TesteUsuarios {
    public static void main(String[] args) {
        // Executa os cenários de pessoa física e instituição. Qualquer falha interrompe a main.
        testarPapeisDoMesmoCpf();
        testarCadastroDeInstituicao();
        System.out.println("Testes de usuários passaram.");
    }

    private static void testarPapeisDoMesmoCpf() {
        var usuarios = new GerenciadorUsuarios();
        // Os dois cadastros usam o mesmo CPF para representar uma pessoa com dois papéis.
        String cpf = "12345678901";
        String email = "ana@example.org";
        usuarios.cadastrarDoador("Ana", email, cpf);
        usuarios.cadastrarDonatario("Ana", email, cpf, "Conta 1", email);
        if (!usuarios.documentoJaCadastradoParaTipo(cpf, Doador.class)
                || !usuarios.documentoJaCadastradoParaTipo(cpf, Donatario.class)) {
            throw new AssertionError("O CPF deveria estar cadastrado nos dois papéis.");
        }
        // Repetir o CPF dentro de um papel já cadastrado deve gerar a exceção de duplicidade.
        esperarDuplicidade(() -> usuarios.cadastrarDoador("Ana", email, cpf));
        esperarDuplicidade(() -> usuarios.cadastrarDonatario("Ana", email, cpf, "Conta 1", email));
        // A busca em maiúsculas deve encontrar a conta de donatário, que é beneficiária.
        var encontrados = usuarios.buscarBeneficiariosPorNome("ANA");
        if (encontrados.size() != 1 || !(encontrados.get(0) instanceof Donatario)) {
            throw new AssertionError("A busca deveria retornar apenas a conta de donatário.");
        }
    }

    private static void testarCadastroDeInstituicao() {
        var usuarios = new GerenciadorUsuarios();
        String cnpj = "12345678000190";
        // Guarda o cadastro em um Runnable para repetir a operação com exatamente os mesmos dados.
        Runnable cadastrar = () -> usuarios.cadastrarInstituicao("Abrigo", "abrigo@example.org",
                cnpj, "Conta 2", cnpj, "Moradia");
        cadastrar.run();
        esperarDuplicidade(cadastrar);
        // Após a recusa da segunda tentativa, a consulta deve encontrar uma única instituição.
        var encontrados = usuarios.buscarBeneficiariosPorNome("abrigo");
        if (encontrados.size() != 1 || !(encontrados.get(0) instanceof InstituicaoParceira)
                || !cnpj.equals(encontrados.get(0).getDocumento())) {
            throw new AssertionError("Deveria haver uma única instituição com o CNPJ informado.");
        }
    }

    // Executa o cadastro recebido. O retorno no catch indica que a duplicidade foi detectada.
    private static void esperarDuplicidade(Runnable cadastro) {
        try {
            cadastro.run();
        } catch (DocumentoJaCadastradoException esperada) {
            return;
        }
        throw new AssertionError("O cadastro duplicado deveria ter sido recusado.");
    }
}
