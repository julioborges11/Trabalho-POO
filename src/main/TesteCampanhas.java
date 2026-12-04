package main;

import gerenciadores.GerenciadorCampanhas;
import modelo.Campanha;
import modelo.CampanhaStatus;
import modelo.Donatario;

import java.math.BigDecimal;
import java.time.LocalDate;

public class TesteCampanhas {
    public static void main(String[] args) {
        // Executa o ciclo de uma campanha e, em outro cadastro, verifica a autorização do solicitante.
        testarCicloDaCampanha();
        testarAutorizacaoECancelamento();
        System.out.println("Testes de campanhas passaram.");
    }

    // Prepara uma campanha com início hoje para que o cenário possa ativá-la durante o teste.
    private static Campanha cadastrarCampanha(GerenciadorCampanhas campanhas) {
        var criador = new Donatario("Ana", "ana@example.org", "12345678901", "Conta 1", "pix-ana");
        var hoje = LocalDate.now();
        campanhas.cadastrarCampanha("Agasalhos", "Inverno", criador, hoje, hoje.plusWeeks(1),
                10, BigDecimal.valueOf(100));
        return campanhas.buscarCampanhaPorCriador(criador).get(0);
    }

    private static void testarCicloDaCampanha() {
        var campanhas = new GerenciadorCampanhas();
        var campanha = cadastrarCampanha(campanhas);
        String id = campanha.getId();
        var criador = campanha.getCriador();
        // O criador inicia a campanha. A consulta de campanhas ativas deve refletir essa mudança.
        campanhas.iniciarCampanha(id, criador);
        if (!campanhas.buscarCampanhasAtivas().contains(campanha)) {
            throw new AssertionError("A campanha iniciada deveria aparecer entre as ativas.");
        }
        // Altera o título e as duas metas e consulta pelo mesmo ID para verificar os novos valores.
        campanhas.editarCampanha(id, criador, "Cobertores", "Inverno", campanha.getDataInicio(),
                campanha.getDataFim(), 20, BigDecimal.valueOf(250));
        var editada = campanhas.buscarCampanhaPorId(id);
        if (!editada.getTitulo().equals("Cobertores") || editada.getMetaItens() != 20
                || editada.getMetaMonetaria().compareTo(BigDecimal.valueOf(250)) != 0) {
            throw new AssertionError("A consulta por ID deveria refletir a edição.");
        }
        // Confere o encerramento tanto no estado da campanha quanto na listagem de ativas.
        campanhas.encerrarCampanha(id, criador);
        if (campanha.getStatus() != CampanhaStatus.INATIVA || !campanhas.buscarCampanhasAtivas().isEmpty()) {
            throw new AssertionError("A campanha encerrada deveria estar inativa.");
        }
    }

    private static void testarAutorizacaoECancelamento() {
        var campanhas = new GerenciadorCampanhas();
        var campanha = cadastrarCampanha(campanhas);
        // Um solicitante com outro CPF deve receber SecurityException e a campanha deve continuar planejada.
        var outro = new Donatario("Bia", "bia@example.org", "98765432100", "Conta 2", "pix-bia");
        try {
            campanhas.iniciarCampanha(campanha.getId(), outro);
            throw new AssertionError("Somente o criador deveria poder iniciar a campanha.");
        } catch (SecurityException esperada) {
            if (campanha.getStatus() != CampanhaStatus.PLANEJADA) {
                throw new AssertionError("A tentativa sem autorização alterou o estado.");
            }
        }
        // Após a tentativa recusada, o próprio criador exerce a permissão de cancelar.
        campanhas.cancelarCampanha(campanha.getId(), campanha.getCriador());
        if (campanha.getStatus() != CampanhaStatus.CANCELADA) {
            throw new AssertionError("O cancelamento pelo criador deveria ser registrado.");
        }
    }
}
