// Crie a pasta `exceptions` no seu pacote `com.tasks`
package com.tasks.exceptions;

public class TarefaNaoEncontradaException extends RuntimeException {
    public TarefaNaoEncontradaException(String mensagem) {
        super(mensagem);
    }
}