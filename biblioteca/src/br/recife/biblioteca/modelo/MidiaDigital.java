package br.recife.biblioteca.modelo;

import java.time.LocalDate;

public class MidiaDigital extends Recurso {
    private double tamanhoMB;
    private String tipoArquivo;
    private LocalDate dataPrevista;

    public MidiaDigital(String id, String titulo, int anoPublicacao, double tamanhoMB, String tipoArquivo) {
        super(id, titulo, anoPublicacao);
        this.tamanhoMB = tamanhoMB; this.tipoArquivo = tipoArquivo;
    }

    public double getTamanhoMB() { return tamanhoMB; }
    public String getTipoArquivo() { return tipoArquivo; }

    @Override
    public boolean emprestar(Usuario u) throws br.recife.biblioteca.exceptions.ItemIndisponivelException {
        if (!isDisponivel()) throw new br.recife.biblioteca.exceptions.ItemIndisponivelException("Mídia já emprestada");
        int dias = Math.max(1, u.prazoDiasPadrao() / 2); // prazo diferenciado
        this.dataPrevista = LocalDate.now().plusDays(dias);
        setDisponivel(false);
        return true;
    }

    @Override
    public void devolver() { setDisponivel(true); }

    @Override
    public LocalDate getDataPrevistaDevolucao() { return dataPrevista; }

    @Override
    public double calcularMulta(long diasAtraso) {
        if (diasAtraso <= 0) return 0.0;
        return diasAtraso * 2.0; // R$2,00 por dia (exemplo)
    }
}
