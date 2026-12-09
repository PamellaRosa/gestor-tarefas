
package br.com.curso.tarefas;

import br.com.curso.tarefas.dominio.GestorTarefas;
import br.com.curso.tarefas.dominio.TarefaComum;
import br.com.curso.tarefas.dominio.TarefaUrgente;
import br.com.curso.tarefas.dominio.Responsavel;
import br.com.curso.tarefas.dominio.Tarefa;
import java.math.BigDecimal;
import java.time.LocalDate;

public class AplicacaoGestorTarefas {

    public static void main(String[] args) {

        GestorTarefas gestor = new GestorTarefas();

        // Cadastro do responsável
        Responsavel responsavel = new Responsavel();
        responsavel.cadastrar("F12345", "Marina Souza");

        // Cadastro da primeira tarefa
        Tarefa tarefaRevisarRequisitos = new TarefaComum();

        tarefaRevisarRequisitos.cadastrar(
                "TAR-001",
                "Revisar requisitos",
                "Conferir os requisitos do projeto",
                3,
                LocalDate.of(2026, 10, 10),
                new BigDecimal("150.00"),
                responsavel);

        // Cadastro da segunda tarefa
        Tarefa tarefaImplementarTela = new TarefaUrgente();

        tarefaImplementarTela.cadastrar(
                "TAR-002",
                "Implementar a tela inicial",
                "Criar a estrutura visual inicial",
                2,
                LocalDate.of(2026, 10, 12),
                new BigDecimal("300.00"),
                responsavel);

        // Cadastro da terceira tarefa
        Tarefa tarefaValidarAplicacao = new TarefaComum();

        tarefaValidarAplicacao.cadastrar(
                "TAR-003",
                "Validar a aplicação",
                "Executar os testes previstos",
                1,
                LocalDate.of(2026, 10, 13),
                new BigDecimal("80.00"),
                responsavel);

        // Adicionar as tarefas cadastradas ao gestor
        gestor.adicionarTarefa(tarefaRevisarRequisitos);
        gestor.adicionarTarefa(tarefaImplementarTela);
        gestor.adicionarTarefa(tarefaValidarAplicacao);

        // Cabeçalho da aplicação
        System.out.println("=== GESTOR DE TAREFAS ===");
        System.out.println("Quantidade de tarefas: "
                + gestor.obterQuantidadeTarefas());

        System.out.println("-----------------------------------");
        System.out.println("Responsável: " + responsavel.obterNome());
        System.out.println("Matrícula: " + responsavel.obterMatricula());
        System.out.println("Ativo: " + responsavel.estaAtivo());
        System.out.println("-----------------------------------");

        // Exibir as tarefas cadastradas
        System.out.println("- " + tarefaRevisarRequisitos.obterTitulo());
        System.out.println("- " + tarefaImplementarTela.obterTitulo());
        System.out.println("- " + tarefaValidarAplicacao.obterTitulo());
        System.out.println("-----------------------------------");

        // Iniciar todas as tarefas pendentes
        System.out.println("Tarefas pendentes: " + gestor.contarPendentes());
        gestor.iniciarTarefasPendentes(); 

        System.out.println(
                "Tarefas em andamento: " + gestor.contarEmAndamento());
        // Fluxo da primeira tarefa
        if (tarefaRevisarRequisitos.estaEmAndamento()) {
            System.out.println("Tarefa 1 iniciada com sucesso.");
        }

        for (int hora = 1; hora <= 3; hora++) {

            boolean registrou = tarefaRevisarRequisitos.registrarHoraTrabalhada();

            if (registrou) {
                System.out.println(
                        "Hora registrada (Tarefa 1): "
                                + tarefaRevisarRequisitos.obterHorasRealizadas());
            }
        }

        System.out.println("Situação final da Tarefa 1: "
                + tarefaRevisarRequisitos.obterSituacao());

        System.out.println("-----------------------------------");

        // Fluxo da segunda tarefa
        while (tarefaImplementarTela.estaEmAndamento()
                && !tarefaImplementarTela.estaConcluida()) {

            if (!tarefaImplementarTela.registrarHoraTrabalhada()) {
                break;
            }

            System.out.println(
                    tarefaImplementarTela.obterTitulo()
                            + ": "
                            + tarefaImplementarTela.obterHorasRealizadas()
                            + " hora(s) trabalhada(s)");
        }

        System.out.println("Situação final da Tarefa 2: "
                + tarefaImplementarTela.obterSituacao());

        System.out.println("-----------------------------------");

        // Fluxo da terceira tarefa
        boolean concluiu = tarefaValidarAplicacao.concluir();

        if (concluiu) {
            System.out.println("Validação concluída.");
        }

        // Escolha de operação
        String operacao = "CONCLUIR";

        switch (operacao) {
            case "INICIAR":
                System.out.println("Operação escolhida: iniciar tarefa.");
                break;

            case "CONCLUIR":
                System.out.println("Operação escolhida: concluir tarefa.");
                break;

            case "CONSULTAR":
                System.out.println("Operação escolhida: consultar tarefa.");
                break;

            default:
                System.out.println("Operação desconhecida.");
        }

        System.out.println("Situação final da Tarefa 3: "
                + tarefaValidarAplicacao.obterSituacao());

        // Busca de tarefa por código
        if (tarefaRevisarRequisitos.possuiCodigo("TAR-001")) {
            System.out.println("Tarefa TAR-001 encontrada.");
        }

        // Consulta de custo
        BigDecimal limite = new BigDecimal("100.00");

        if (tarefaRevisarRequisitos.possuiCustoAcimaDe(limite)) {
            System.out.println("A tarefa possui custo acima de R$ 100,00.");
        }

        // Resumo final
        System.out.println();
        System.out.println("=== RESUMO FINAL ===");

        System.out.println(
                tarefaRevisarRequisitos.obterCodigo()
                        + " - "
                        + tarefaRevisarRequisitos.obterTitulo()
                        + " - "
                        + tarefaRevisarRequisitos.obterSituacao());

        System.out.println(
                tarefaImplementarTela.obterCodigo()
                        + " - "
                        + tarefaImplementarTela.obterTitulo()
                        + " - "
                        + tarefaImplementarTela.obterSituacao());

        System.out.println(
                tarefaValidarAplicacao.obterCodigo()
                        + " - "
                        + tarefaValidarAplicacao.obterTitulo()
                        + " - "
                        + tarefaValidarAplicacao.obterSituacao());
    }
}