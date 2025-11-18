package br.recife.biblioteca.modelo;

public abstract class Usuario {
    private final String id;
    private String nome;
    private String documento;

    public Usuario(String id, String nome, String documento) {
        if (id == null || id.isBlank()) throw new IllegalArgumentException("id inválido");
        this.id = id;
        setNome(nome);
        setDocumento(documento);
    }

    public String getId() { return id; }
    public String getNome() { return nome; }
    public void setNome(String nome) { if (nome==null||nome.isBlank()) throw new IllegalArgumentException("nome inválido"); this.nome = nome; }
    public String getDocumento() { return documento; }
    public void setDocumento(String documento) { if (documento==null||documento.isBlank()) throw new IllegalArgumentException("documento inválido"); this.documento = documento; }

    // polimórfico: prazo padrão em dias
    public abstract int prazoDiasPadrao();
    // fator de multa (multiplica a multa base do recurso)
    public abstract double fatorMulta();

    @Override
    public String toString() {
        return String.format("Usuario{id='%s', nome='%s', doc='%s'}", id, nome, documento);
    }
}
