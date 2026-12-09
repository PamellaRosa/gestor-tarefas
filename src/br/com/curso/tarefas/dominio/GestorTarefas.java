package br.com.curso.tarefas.dominio;

import java.util.ArrayList;
import java.util.List;

public class GestorTarefas {

    private List<Tarefa> tarefas = new ArrayList<>();

    public void adicionarTarefa(Tarefa tarefa) {
        tarefas.add(tarefa);
    }

    public int obterQuantidadeTarefas() {
        return tarefas.size();
    }

    public void iniciarTarefasPendentes() {
        for (Tarefa tarefa : tarefas) {
            if (tarefa.estaPendente()) {
                tarefa.iniciar();
            }
        }
    }

    public int contarPendentes() {
        int quantidade = 0;

        for (Tarefa tarefa : tarefas) {
            if (tarefa.estaPendente()) {
                quantidade++;
            }
        }

        return quantidade;
    }

    public int contarEmAndamento() {
        int quantidade = 0;

        for (Tarefa tarefa : tarefas) {
            if (tarefa.estaEmAndamento()) {
                quantidade++;
            }
        }

        return quantidade;
    }

    public int contarTarefasDoResponsavel(String matricula) {
        int quantidade = 0;

        for (Tarefa tarefa : tarefas) {
            if (tarefa.possuiResponsavel(matricula)) {
                quantidade++;
            }
        }

        return quantidade;
    }

     public int contarConcluidas() {
        int quantidade = 0;

        for (Tarefa tarefa : tarefas) {
            if (tarefa.estaConcluida()) {
                quantidade++;
            }
        }

        return quantidade;
    }

    public void exibirTarefasDoResponsavel(String matricula) {
        for (Tarefa tarefa : tarefas) {
            if (tarefa.possuiResponsavel(matricula)) {
                System.out.println(tarefa.obterTitulo());
            }
        }
    }
}