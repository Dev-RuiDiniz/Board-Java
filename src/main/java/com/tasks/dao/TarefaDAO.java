package com.tasks.dao;

import com.tasks.model.Tarefa;
import java.util.ArrayList;
import java.util.List;

public class TarefaDAO implements ITarefaDAO {
    private static List<Tarefa> tarefas = new ArrayList<>();

    @Override
    public void adicionar(Tarefa tarefa) {
        tarefas.add(tarefa);
    }

    @Override
    public Tarefa buscarPorId(int id) {
        for (Tarefa tarefa : tarefas) {
            if (tarefa.getId() == id) {
                return tarefa;
            }
        }
        return null;
    }

    @Override
    public List<Tarefa> listarTodos() {
        return new ArrayList<>(tarefas);
    }

    @Override
    public List<Tarefa> buscarPorStatus(String status) {
        List<Tarefa> tarefasFiltradas = new ArrayList<>();
        for (Tarefa tarefa : tarefas) {
            if (tarefa.getStatus().equalsIgnoreCase(status)) {
                tarefasFiltradas.add(tarefa);
            }
        }
        return tarefasFiltradas;
    }

    @Override
    public void remover(int id) {
        tarefas.removeIf(tarefa -> tarefa.getId() == id);
    }

    @Override
    public void atualizar(Tarefa tarefaAtualizada) {
        Tarefa tarefaExistente = buscarPorId(tarefaAtualizada.getId());
        if (tarefaExistente != null) {
            tarefaExistente.setTitulo(tarefaAtualizada.getTitulo());
            tarefaExistente.setDescricao(tarefaAtualizada.getDescricao());
            tarefaExistente.setStatus(tarefaAtualizada.getStatus());
        }
    }
}