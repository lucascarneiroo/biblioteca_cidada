package br.recife.biblioteca.modelo;

import java.time.LocalDate;

public abstract class Recurso implements br.recife.biblioteca.modelo.Emprestavel {
    private final String id;
    private String titulo;
    private int anoPublicacao;
    private boolean disponivel = true;

    public Recurso(String id, String titulo, int anoPublicacao) {
        if (id == null || id.isBlank()) throw new IllegalArgumentException("id inválido");
        setTitulo(titulo);
        setAnoPublicacao(anoPublicacao);
        this.id = id;
    }

    public String getId() { return id; }
    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) {
        if (titulo == null || titulo.isBlank()) throw new IllegalArgumentException("Título não pode ser vazio");
        this.titulo = titulo;
    }
    public int getAnoPublicacao() { return anoPublicacao; }
    public void setAnoPublicacao(int anoPublicacao) {
        if (anoPublicacao <= 0) throw new IllegalArgumentException("Ano deve ser > 0");
        this.anoPublicacao = anoPublicacao;
    }
    public boolean isDisponivel() { return disponivel; }
    protected void setDisponivel(boolean disponivel) { this.disponivel = disponivel; }

    public String getDescricao() {
        return String.format("%s (%d) - %s", titulo, anoPublicacao, disponivel ? "Disponível" : "Emprestado");
    }

    @Override
    public String toString() {
        return "Recurso{" + "id='" + id + '\'' + ", titulo='" + titulo + '\'' + ", ano=" + anoPublicacao + ", disponivel=" + disponivel + '}';
    }

    // método abstrato para cálculo de multa, por dias de atraso
    public abstract double calcularMulta(long diasAtraso);
}
// code here