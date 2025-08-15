package com.tasks.service;

import com.tasks.dao.ITarefaDAO;
import com.tasks.dao.TarefaDAO;
import com.tasks.dto.TarefaDTO;
import com.tasks.exceptions.TarefaNaoEncontradaException;
import com.tasks.model.Tarefa;
import java.util.ArrayList;
import java.util.List;

public class TarefaService {
    private ITarefaDAO tarefaDAO;

    public TarefaService() {
        this.tarefaDAO = new TarefaDAO();
    }

    public TarefaService(ITarefaDAO tarefaDAO) {
        this.tarefaDAO = tarefaDAO;
    }

    public void adicionarTarefa(String titulo, String descricao) {
        if (titulo == null || titulo.trim().isEmpty()) {
            System.out.println("O título da tarefa não pode ser vazio.");
            return;
        }
        Tarefa novaTarefa = new Tarefa(titulo, descricao);
        tarefaDAO.adicionar(novaTarefa);
        System.out.println("Tarefa '" + titulo + "' adicionada com sucesso!");
    }

    public List<TarefaDTO> listarTodasAsTarefas() {
        List<Tarefa> tarefas = tarefaDAO.listarTodos();
        List<TarefaDTO> tarefasDTO = new ArrayList<>();
        for (Tarefa tarefa : tarefas) {
            tarefasDTO.add(new TarefaDTO(tarefa.getId(), tarefa.getTitulo(), tarefa.getDescricao(), tarefa.getStatus()));
        }
        return tarefasDTO;
    }

    public List<TarefaDTO> buscarTarefasPorStatus(String status) {
        List<Tarefa> tarefas = tarefaDAO.buscarPorStatus(status);
        List<TarefaDTO> tarefasDTO = new ArrayList<>();
        for (Tarefa tarefa : tarefas) {
            tarefasDTO.add(new TarefaDTO(tarefa.getId(), tarefa.getTitulo(), tarefa.getDescricao(), tarefa.getStatus()));
        }
        return tarefasDTO;
    }

    public TarefaDTO buscarTarefaPorId(int id) {
        Tarefa tarefa = tarefaDAO.buscarPorId(id);
        if (tarefa == null) {
            throw new TarefaNaoEncontradaException("Tarefa com ID " + id + " não encontrada.");
        }
        return new TarefaDTO(tarefa.getId(), tarefa.getTitulo(), tarefa.getDescricao(), tarefa.getStatus());
    }

    public void removerTarefa(int id) {
        Tarefa tarefaParaRemover = tarefaDAO.buscarPorId(id);
        if (tarefaParaRemover == null) {
            throw new TarefaNaoEncontradaException("Tarefa com ID " + id + " não encontrada.");
        }
        tarefaDAO.remover(id);
        System.out.println("Tarefa com ID " + id + " removida com sucesso.");
    }

    // Método para atualizar APENAS o status
    public void atualizarStatusTarefa(int id, String novoStatus) {
        Tarefa tarefa = tarefaDAO.buscarPorId(id);
        if (tarefa == null) {
            throw new TarefaNaoEncontradaException("Tarefa com ID " + id + " não encontrada.");
        }
        if (novoStatus.equalsIgnoreCase("A Fazer") || novoStatus.equalsIgnoreCase("Em Andamento") || novoStatus.equalsIgnoreCase("Concluido")) {
            tarefa.setStatus(novoStatus);
            tarefaDAO.atualizar(tarefa);
            System.out.println("Status da tarefa com ID " + id + " atualizado para '" + novoStatus + "'.");
        } else {
            System.out.println("Status inválido. Use 'A Fazer', 'Em Andamento' ou 'Concluído'.");
        }
    }

    // NOVO MÉTODO: Atualizar múltiplos campos da tarefa
    public void atualizarTarefa(TarefaDTO tarefaDTO) {
        Tarefa tarefaExistente = tarefaDAO.buscarPorId(tarefaDTO.getId());
        if (tarefaExistente == null) {
            throw new TarefaNaoEncontradaException("Tarefa com ID " + tarefaDTO.getId() + " não encontrada.");
        }

        // Se o título do DTO não for nulo/vazio, atualiza o título da entidade
        if (tarefaDTO.getTitulo() != null && !tarefaDTO.getTitulo().trim().isEmpty()) {
            tarefaExistente.setTitulo(tarefaDTO.getTitulo());
        }

        // Se a descrição do DTO não for nula/vazia, atualiza a descrição da entidade
        if (tarefaDTO.getDescricao() != null && !tarefaDTO.getDescricao().trim().isEmpty()) {
            tarefaExistente.setDescricao(tarefaDTO.getDescricao());
        }

        // Se o status do DTO for válido, atualiza o status
        if (tarefaDTO.getStatus() != null && (tarefaDTO.getStatus().equalsIgnoreCase("A Fazer") || tarefaDTO.getStatus().equalsIgnoreCase("Em Andamento") || tarefaDTO.getStatus().equalsIgnoreCase("Concluído"))) {
            tarefaExistente.setStatus(tarefaDTO.getStatus());
        }

        tarefaDAO.atualizar(tarefaExistente);
        System.out.println("Tarefa com ID " + tarefaDTO.getId() + " atualizada com sucesso.");
    }
}