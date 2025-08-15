package com.tasks.ui;

import com.tasks.dao.TarefaDAO;
import com.tasks.dto.TarefaDTO;
import com.tasks.exceptions.TarefaNaoEncontradaException;
import com.tasks.service.TarefaService;
import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;

public class Main {
    private static TarefaService tarefaService = new TarefaService(new TarefaDAO());
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        int opcao = -1;
        while (opcao != 0) {
            exibirMenu();
            try {
                opcao = scanner.nextInt();
                scanner.nextLine();
                processarOpcao(opcao);
            } catch (InputMismatchException e) {
                System.out.println("Entrada inválida. Por favor, digite um número.");
                scanner.nextLine();
            }
        }
        System.out.println("Encerrando o Board de Tarefas. Até mais!");
        scanner.close();
    }

    private static void exibirMenu() {
        System.out.println("\n=== Board de Tarefas ===");
        System.out.println("1. Adicionar nova tarefa");
        System.out.println("2. Listar todas as tarefas");
        System.out.println("3. Atualizar status de uma tarefa");
        System.out.println("4. Remover tarefa");
        System.out.println("5. Buscar tarefas por status");
        System.out.println("6. Atualizar título/descrição da tarefa"); // Nova opção
        System.out.println("0. Sair");
        System.out.print("Escolha uma opção: ");
    }

    private static void processarOpcao(int opcao) {
        try {
            switch (opcao) {
                case 1:
                    adicionarTarefa();
                    break;
                case 2:
                    listarTarefas();
                    break;
                case 3:
                    atualizarStatusTarefa();
                    break;
                case 4:
                    removerTarefa();
                    break;
                case 5:
                    buscarTarefasPorStatus();
                    break;
                case 6:
                    atualizarTarefa(); // Novo método
                    break;
                case 0:
                    break;
                default:
                    System.out.println("Opção inválida. Tente novamente.");
            }
        } catch (TarefaNaoEncontradaException e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }

    private static void adicionarTarefa() {
        // ... (código existente)
    }

    private static void listarTarefas() {
        // ... (código existente)
    }

    private static void atualizarStatusTarefa() {
        // ... (código existente)
    }

    private static void removerTarefa() {
        // ... (código existente)
    }

    private static void buscarTarefasPorStatus() {
        // ... (código existente)
    }

    // NOVO MÉTODO: Atualizar título e descrição
    private static void atualizarTarefa() {
        try {
            System.out.print("Digite o ID da tarefa para atualizar: ");
            int id = scanner.nextInt();
            scanner.nextLine();
            
            TarefaDTO tarefaExistente = tarefaService.buscarTarefaPorId(id);
            System.out.println("\nTarefa selecionada: ");
            System.out.println(tarefaExistente);

            System.out.println("Pressione Enter para pular a atualização do campo.");
            System.out.print("Digite o novo título: ");
            String novoTitulo = scanner.nextLine();
            
            System.out.print("Digite a nova descrição: ");
            String novaDescricao = scanner.nextLine();
            
            // Cria um DTO para passar para o Service, usando os valores existentes se o novo valor for nulo/vazio
            String tituloParaAtualizar = novoTitulo.trim().isEmpty() ? tarefaExistente.getTitulo() : novoTitulo;
            String descricaoParaAtualizar = novaDescricao.trim().isEmpty() ? tarefaExistente.getDescricao() : novaDescricao;
            
            // O status não é atualizado por este método, mas para ser genérico poderíamos passar null
            TarefaDTO tarefaParaAtualizar = new TarefaDTO(id, tituloParaAtualizar, descricaoParaAtualizar, tarefaExistente.getStatus());
            
            tarefaService.atualizarTarefa(tarefaParaAtualizar);
            
        } catch (TarefaNaoEncontradaException | InputMismatchException e) {
            System.out.println("Erro: " + e.getMessage());
            if (e instanceof InputMismatchException) {
                 scanner.nextLine();
            }
        }
    }
}