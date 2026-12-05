package main;

import excecao.EntradaEncerradaException;
import excecao.DocumentoJaCadastradoException;
import excecao.PlataformaDoacaoException;
import gerenciadores.GerenciadorUsuarios;
import modelo.*;
import java.util.List;


public class TesteUsuarios {
    private final Entrada entrada = new Entrada();
    private final GerenciadorUsuarios usuarios = new GerenciadorUsuarios();

    public static void main(String[] args) {
        new TesteUsuarios().executar();
    }

    private void executar() {
        while (true) {
            System.out.println("\nUsuários");
            System.out.println("1 - Cadastrar doador");
            System.out.println("2 - Cadastrar donatário");
            System.out.println("3 - Cadastrar instituição");
            System.out.println("4 - Consultar documento");
            System.out.println("5 - Consultar documento por tipo de conta");
            System.out.println("6 - Buscar beneficiários por nome");
            System.out.println("0 - Sair");
            try {
                int opcao = entrada.inteiro("Opção");
                switch (opcao) {
                    case 0:
                        return;
                    case 1:
                    case 2:
                    case 3:
                        cadastrar(opcao);
                        break;
                    case 4:
                        informarCadastro(usuarios.documentoJaCadastrado(entrada.ler("Documento")));
                        break;
                    case 5:
                        String documento = entrada.ler("Documento");
                        List<Class<? extends Usuario>> tipos = List.of(Doador.class, Donatario.class, InstituicaoParceira.class);
                        var tipo = entrada.escolher("Tipo de conta", tipos, Class::getSimpleName);
                        informarCadastro(usuarios.documentoJaCadastradoParaTipo(documento, tipo));
                        break;
                    case 6:
                        var encontrados = usuarios.buscarBeneficiariosPorNome(entrada.ler("Nome ou parte do nome"));
                        if (encontrados.isEmpty()) System.out.println("Nenhum beneficiário encontrado.");
                        for (Usuario u : encontrados) System.out.println(u.getNome() + " | " + u.getDocumento());
                        break;
                    default:
                        System.out.println("Opção inválida.");
                        break;
                }
            } catch (EntradaEncerradaException e) {
                return;
            } catch (PlataformaDoacaoException | DocumentoJaCadastradoException e) {
                System.out.println("Operação recusada: " + e.getMessage());
            }
        }
    }

    private void cadastrar(int opcao) {
        String nome = entrada.ler("Nome");
        String email = entrada.ler("E-mail");
        String documento = entrada.ler(opcao == 3 ? "CNPJ (somente dígitos)" : "CPF (somente dígitos)");
        Usuario u;
        switch (opcao) {
            case 1:
                u = usuarios.cadastrarDoador(nome, email, documento);
                break;
            case 2:
                u = usuarios.cadastrarDonatario(nome, email, documento, entrada.ler("Dados bancários"), entrada.ler("Chave Pix"));
                break;
            default:
                u = usuarios.cadastrarInstituicao(nome, email, documento, entrada.ler("Dados bancários"), entrada.ler("Chave Pix"), entrada.ler("Causa"));
                break;
        }
        System.out.println("Cadastro realizado: " + u.getNome());
    }

    private void informarCadastro(boolean encontrado) {
        System.out.println(encontrado ? "Documento cadastrado." : "Documento não encontrado.");
    }
}
