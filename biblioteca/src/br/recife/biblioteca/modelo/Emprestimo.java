package br.recife.biblioteca.modelo;

import java.time.LocalDate;

public class Emprestimo {
    private final Recurso recurso;
    private final Usuario usuario;
    private final LocalDate dataEmprestimo;
    private final LocalDate dataPrevista;
    private LocalDate dataDevolucao;

    public Emprestimo(Recurso recurso, Usuario usuario) {
        this.recurso = recurso;
        this.usuario = usuario;
        this.dataEmprestimo = LocalDate.now();
        this.dataPrevista = recurso.getDataPrevistaDevolucao();
    }

    public Recurso getRecurso() { return recurso; }
    public Usuario getUsuario() { return usuario; }
    public LocalDate getDataEmprestimo() { return dataEmprestimo; }
    public LocalDate getDataPrevista() { return dataPrevista; }
    public LocalDate getDataDevolucao() { return dataDevolucao; }
    public void setDataDevolucao(LocalDate d) { this.dataDevolucao = d; }

    public boolean isAtrasado() {
        if (dataDevolucao == null) return LocalDate.now().isAfter(dataPrevista);
        return dataDevolucao.isAfter(dataPrevista);
    }

    public double calcularMulta() {
        LocalDate fim = (dataDevolucao == null) ? LocalDate.now() : dataDevolucao;
        long dias = java.time.temporal.ChronoUnit.DAYS.between(dataPrevista, fim);
        if (dias <= 0) return 0.0;
        double base = recurso.calcularMulta(dias);
        return base * usuario.fatorMulta();
    }

    @Override
    public String toString() {
        return String.format("Emprestimo{recurso=%s, usuario=%s, dataEmp=%s, prev=%s, devol=%s}",
                recurso.getTitulo(), usuario.getNome(), dataEmprestimo, dataPrevista, dataDevolucao);
    }
}
