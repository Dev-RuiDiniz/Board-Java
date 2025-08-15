package com.tasks.dao;

import com.tasks.model.Tarefa;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class TarefaDAOTest {

    private TarefaDAO tarefaDAO;

    @BeforeEach
    void setUp() {
        // Inicializa o DAO antes de cada teste para garantir que a lista esteja vazia
        // Usamos uma nova instância para cada teste
        tarefaDAO = new TarefaDAO();
        // Limpamos a lista estática para garantir isolamento entre os testes
        tarefaDAO.listarTodos().clear(); 
    }

    @Test
    void testAdicionarTarefa() {
        Tarefa tarefa = new Tarefa("Testar DAO", "Teste de adicionar");
        tarefaDAO.adicionar(tarefa);
        assertEquals(1, tarefaDAO.listarTodos().size(), "A lista de tarefas deve ter 1 item.");
    }

    @Test
    void testBuscarPorIdExistente() {
        Tarefa tarefa = new Tarefa("Tarefa de Busca", "Buscando por ID");
        tarefaDAO.adicionar(tarefa);
        Tarefa encontrada = tarefaDAO.buscarPorId(tarefa.getId());
        assertNotNull(encontrada, "A tarefa deve ser encontrada.");
        assertEquals("Tarefa de Busca", encontrada.getTitulo(), "O título da tarefa deve ser 'Tarefa de Busca'.");
    }

    @Test
    void testBuscarPorIdInexistente() {
        Tarefa encontrada = tarefaDAO.buscarPorId(999);
        assertNull(encontrada, "A tarefa não deve ser encontrada.");
    }

    @Test
    void testRemoverTarefaExistente() {
        Tarefa tarefa = new Tarefa("Tarefa para Remover", "Remoção de item");
        tarefaDAO.adicionar(tarefa);
        tarefaDAO.remover(tarefa.getId());
        assertEquals(0, tarefaDAO.listarTodos().size(), "A lista de tarefas deve estar vazia após a remoção.");
    }

    @Test
    void testListarTodos() {
        tarefaDAO.adicionar(new Tarefa("Tarefa 1", "Desc 1"));
        tarefaDAO.adicionar(new Tarefa("Tarefa 2", "Desc 2"));
        assertEquals(2, tarefaDAO.listarTodos().size(), "A lista deve conter 2 tarefas.");
    }

    @Test
    void testAtualizarTarefa() {
        Tarefa tarefaOriginal = new Tarefa("Título Antigo", "Descricao Antiga");
        tarefaDAO.adicionar(tarefaOriginal);

        Tarefa tarefaAtualizada = new Tarefa("Título Novo", "Descricao Nova");
        tarefaAtualizada.setStatus("Concluido");
        tarefaAtualizada.setTitulo("Titulo Novo");
        tarefaAtualizada.setDescricao("Descricao Nova");
        // O ID é o mesmo, para atualizar a tarefa original
        tarefaAtualizada.setId(tarefaOriginal.getId());
        
        tarefaDAO.atualizar(tarefaAtualizada);
        
        Tarefa tarefaEncontrada = tarefaDAO.buscarPorId(tarefaOriginal.getId());
        assertEquals("Titulo Novo", tarefaEncontrada.getTitulo(), "O título deve ser atualizado.");
        assertEquals("Concluido", tarefaEncontrada.getStatus(), "O status deve ser atualizado.");
    }
}