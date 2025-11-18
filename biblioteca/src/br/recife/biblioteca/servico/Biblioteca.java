package br.recife.biblioteca.servico;

import br.recife.biblioteca.modelo.*;
import br.recife.biblioteca.exceptions.ItemIndisponivelException;

import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;

public class Biblioteca {
    private final Map<String, Usuario> usuarios = new HashMap<>();
    private final Map<String, Recurso> recursos = new HashMap<>();
    private final List<Emprestimo> emprestimos = new ArrayList<>();

    // CRUD Usuario
    public void adicionarUsuario(Usuario u) { usuarios.put(u.getId(), u); }
    public Usuario buscarUsuario(String id) { return usuarios.get(id); }
    public List<Usuario> listarUsuarios() { return Collections.unmodifiableList(new ArrayList<>(usuarios.values())); }
    public void removerUsuario(String id) { usuarios.remove(id); }

    // CRUD Recurso
    public void adicionarRecurso(Recurso r) { recursos.put(r.getId(), r); }
    public Recurso buscarRecurso(String id) { return recursos.get(id); }
    public List<Recurso> listarRecursos() { return Collections.unmodifiableList(new ArrayList<>(recursos.values())); }
    public void removerRecurso(String id) { recursos.remove(id); }

    // buscar por título (simples contains)
    public List<Recurso> buscarPorTitulo(String titulo) {
        return recursos.values().stream().filter(r -> r.getTitulo().toLowerCase().contains(titulo.toLowerCase())).collect(Collectors.toList());
    }

    public Emprestimo registrarEmprestimo(String recursoId, String usuarioId) throws ItemIndisponivelException {
        Recurso r = buscarRecurso(recursoId);
        Usuario u = buscarUsuario(usuarioId);
        if (r == null) throw new IllegalArgumentException("Recurso não encontrado");
        if (u == null) throw new IllegalArgumentException("Usuário não encontrado");
        r.emprestar(u);
        Emprestimo e = new Emprestimo(r,u);
        emprestimos.add(e);
        return e;
    }

    public double registrarDevolucao(String recursoId) {
        Emprestimo e = emprestimos.stream().filter(x -> x.getRecurso().getId().equals(recursoId) && x.getDataDevolucao() == null).findFirst().orElse(null);
        if (e == null) throw new IllegalStateException("Empréstimo não encontrado");
        e.getRecurso().devolver();
        e.setDataDevolucao(LocalDate.now());
        return e.calcularMulta();
    }

    public List<Emprestimo> listarEmprestimosAtuais() {
        return emprestimos.stream().filter(e -> e.getDataDevolucao()==null).collect(Collectors.toList());
    }

    public List<Emprestimo> listarEmprestimosAtrasados() {
        return emprestimos.stream().filter(e -> e.isAtrasado() && e.getDataDevolucao()==null).collect(Collectors.toList());
    }

    public List<Emprestimo> historicoPorUsuario(String usuarioId) {
        return emprestimos.stream().filter(e -> e.getUsuario().getId().equals(usuarioId)).collect(Collectors.toList());
    }
}
