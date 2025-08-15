package com.tasks.dao;

import com.tasks.model.Tarefa;
import java.util.List;

public interface ITarefaDAO {
    void adicionar(Tarefa tarefa);
    Tarefa buscarPorId(int id);
    List<Tarefa> listarTodos();
    List<Tarefa> buscarPorStatus(String status);
    void remover(int id);
    void atualizar(Tarefa tarefaAtualizada);
}