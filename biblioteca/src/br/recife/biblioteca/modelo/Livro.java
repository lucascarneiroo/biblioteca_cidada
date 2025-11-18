package br.recife.biblioteca.modelo;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Livro extends Recurso {
    private final List<Capitulo> capitulos = new ArrayList<>();
    private LocalDate dataPrevista;

    public Livro(String id, String titulo, int anoPublicacao) {
        super(id, titulo, anoPublicacao);
    }

    public void adicionarCapitulo(Capitulo c) { capitulos.add(c); }
    public void removerCapitulo(Capitulo c) { capitulos.remove(c); }
    public List<Capitulo> getCapitulos() { return Collections.unmodifiableList(capitulos); }

    @Override
    public boolean emprestar(Usuario u) throws br.recife.biblioteca.exceptions.ItemIndisponivelException {
        if (!isDisponivel()) throw new br.recife.biblioteca.exceptions.ItemIndisponivelException("Livro já emprestado");
        int dias = u.prazoDiasPadrao();
        this.dataPrevista = LocalDate.now().plusDays(dias);
        setDisponivel(false);
        return true;
    }

    @Override
    public void devolver() {
        setDisponivel(true);
    }

    @Override
    public LocalDate getDataPrevistaDevolucao() { return dataPrevista; }

    @Override
    public double calcularMulta(long diasAtraso) {
        if (diasAtraso <= 0) return 0.0;
        return diasAtraso * 1.0; // R$1,00 por dia (exemplo)
    }
}
