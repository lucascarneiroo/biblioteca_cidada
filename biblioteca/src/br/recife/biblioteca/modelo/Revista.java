package br.recife.biblioteca.modelo;

import java.time.LocalDate;

public class Revista extends Recurso {
    private String edicao;
    private int carenciaDias = 2; // carência sem multa
    private LocalDate dataPrevista;

    public Revista(String id, String titulo, int anoPublicacao, String edicao) {
        super(id, titulo, anoPublicacao);
        this.edicao = edicao;
    }

    public String getEdicao() { return edicao; }
    public void setEdicao(String edicao) { this.edicao = edicao; }

    @Override
    public boolean emprestar(Usuario u) throws br.recife.biblioteca.exceptions.ItemIndisponivelException {
        if (!isDisponivel()) throw new br.recife.biblioteca.exceptions.ItemIndisponivelException("Revista já emprestada");
        int dias = u.prazoDiasPadrao();
        this.dataPrevista = java.time.LocalDate.now().plusDays(dias);
        setDisponivel(false);
        return true;
    }

    @Override
    public void devolver() { setDisponivel(true); }

    @Override
    public java.time.LocalDate getDataPrevistaDevolucao() { return dataPrevista; }

    @Override
    public double calcularMulta(long diasAtraso) {
        if (diasAtraso <= carenciaDias) return 0.0;
        return (diasAtraso - carenciaDias) * 0.5; // R$0.50 por dia após carência
    }
}
