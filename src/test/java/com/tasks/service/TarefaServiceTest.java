package com.tasks.service;

import com.tasks.dao.ITarefaDAO;
import com.tasks.dto.TarefaDTO;
import com.tasks.exceptions.TarefaNaoEncontradaException;
import com.tasks.model.Tarefa;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class TarefaServiceTest {

    @Mock
    private ITarefaDAO tarefaDAO; // Mock da interface do DAO

    @InjectMocks
    private TarefaService tarefaService; // Injeta o mock no Service

    @Test
    void testAdicionarTarefa() {
        tarefaService.adicionarTarefa("Título Teste", "Descrição Teste");
        verify(tarefaDAO, times(1)).adicionar(any(Tarefa.class));
    }

    @Test
    void testAdicionarTarefaComTituloVazioNaoAdiciona() {
        tarefaService.adicionarTarefa("", "Descrição Teste");
        verify(tarefaDAO, never()).adicionar(any(Tarefa.class));
    }

    @Test
    void testListarTodasAsTarefas() {
        List<Tarefa> tarefasDoDao = List.of(new Tarefa("Tarefa 1", "Desc 1"), new Tarefa("Tarefa 2", "Desc 2"));
        when(tarefaDAO.listarTodos()).thenReturn(tarefasDoDao);

        List<TarefaDTO> tarefasDTO = tarefaService.listarTodasAsTarefas();

        assertNotNull(tarefasDTO);
        assertEquals(2, tarefasDTO.size());
        verify(tarefaDAO, times(1)).listarTodos();
    }

    @Test
    void testBuscarPorIdExistenteRetornaDTO() {
        Tarefa tarefa = new Tarefa("Busca por ID", "Teste de busca");
        when(tarefaDAO.buscarPorId(tarefa.getId())).thenReturn(tarefa);

        TarefaDTO dto = tarefaService.buscarTarefaPorId(tarefa.getId());

        assertNotNull(dto);
        assertEquals(tarefa.getTitulo(), dto.getTitulo());
    }

    @Test
    void testBuscarPorIdInexistenteLancaExcecao() {
        when(tarefaDAO.buscarPorId(999)).thenReturn(null);

        assertThrows(TarefaNaoEncontradaException.class, () -> tarefaService.buscarTarefaPorId(999));
    }
}