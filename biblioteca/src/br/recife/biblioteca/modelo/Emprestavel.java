package br.recife.biblioteca.modelo;

import java.time.LocalDate;

public interface Emprestavel {
    boolean emprestar(Usuario u) throws br.recife.biblioteca.exceptions.ItemIndisponivelException;
    void devolver();
    LocalDate getDataPrevistaDevolucao();
}
