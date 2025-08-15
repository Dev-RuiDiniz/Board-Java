package com.tasks.model;

public class Tarefa {
    private static int proximoId = 1;

    private int id;
    private String titulo;
    private String descricao;
    private String status;

    public Tarefa(String titulo, String descricao) {
        this.id = proximoId++;
        this.titulo = titulo;
        this.descricao = descricao;
        this.status = "A Fazer";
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

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return "ID: " + id + "\n" +
               "Título: " + titulo + "\n" +
               "Descrição: " + descricao + "\n" +
               "Status: " + status + "\n";
    }
}