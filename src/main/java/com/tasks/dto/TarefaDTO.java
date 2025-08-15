package com.tasks.dto;

public class TarefaDTO {
    private int id;
    private String titulo;
    private String descricao;
    private String status;

    public TarefaDTO(int id, String titulo, String descricao, String status) {
        this.id = id;
        this.titulo = titulo;
        this.descricao = descricao;
        this.status = status;
    }

    public int getId() {
        return id;
    }

    public String getTitulo() {
        return titulo;
    }

    public String getDescricao() {
        return descricao;
    }

    public String getStatus() {
        return status;
    }

    @Override
    public String toString() {
        return "ID: " + id + "\n" +
               "Título: " + titulo + "\n" +
               "Descrição: " + descricao + "\n" +
               "Status: " + status + "\n";
    }
}