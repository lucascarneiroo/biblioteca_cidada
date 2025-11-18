package br.recife.biblioteca.modelo;

public class Capitulo {
    private int numero;
    private String titulo;
    private int paginas;

    public Capitulo(int numero, String titulo, int paginas) {
        if (numero <= 0) throw new IllegalArgumentException("numero deve ser > 0");
        if (titulo == null || titulo.isBlank()) throw new IllegalArgumentException("titulo inválido");
        if (paginas <= 0) throw new IllegalArgumentException("paginas deve ser > 0");
        this.numero = numero; this.titulo = titulo; this.paginas = paginas;
    }

    public int getNumero() { return numero; }
    public String getTitulo() { return titulo; }
    public int getPaginas() { return paginas; }

    @Override
    public String toString() {
        return String.format("Capítulo %d: %s (%d páginas)", numero, titulo, paginas);
    }
}
