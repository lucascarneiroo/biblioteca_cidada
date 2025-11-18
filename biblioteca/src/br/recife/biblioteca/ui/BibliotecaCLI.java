package br.recife.biblioteca.ui;

import br.recife.biblioteca.modelo.*;
import br.recife.biblioteca.servico.Biblioteca;
import br.recife.biblioteca.exceptions.ItemIndisponivelException;

import java.util.List;
import java.util.Scanner;

public class BibliotecaCLI {
    private final Biblioteca biblioteca = new Biblioteca();
    private final Scanner sc = new Scanner(System.in);

    public void iniciar() {
        seed();
        boolean sair = false;
        while (!sair) {
            mostrarMenu();
            String opt = sc.nextLine().trim();
            switch (opt) {
                case "1" -> cadastrarUsuario();
                case "2" -> cadastrarRecurso();
                case "3" -> emprestar();
                case "4" -> devolver();
                case "5" -> listarRecursos();
                case "6" -> listarEmprestimosAtrasados();
                case "7" -> historicoUsuario();
                case "0" -> sair = true;
                default -> System.out.println("Opção inválida");
            }
        }
        System.out.println("Saindo...");
    }

    private void mostrarMenu() {
        System.out.println("--- Biblioteca Cidadã ---");
        System.out.println("1) Cadastrar usuário");
        System.out.println("2) Cadastrar recurso");
        System.out.println("3) Emprestar");
        System.out.println("4) Devolver");
        System.out.println("5) Listar recursos");
        System.out.println("6) Empréstimos atrasados");
        System.out.println("7) Histórico por usuário");
        System.out.println("0) Sair");
        System.out.print("Escolha: ");
    }

    private void cadastrarUsuario() {
        System.out.print("Tipo (aluno/servidor/visitante): ");
        String tipo = sc.nextLine().trim().toLowerCase();
        System.out.print("Id: "); String id = sc.nextLine();
        System.out.print("Nome: "); String nome = sc.nextLine();
        System.out.print("Documento: "); String doc = sc.nextLine();
        Usuario u;
        switch (tipo) {
            case "aluno" -> u = new Aluno(id,nome,doc);
            case "servidor" -> u = new Servidor(id,nome,doc);
            case "visitante" -> u = new Visitante(id,nome,doc);
            default -> { System.out.println("Tipo inválido"); return; }
        }
        biblioteca.adicionarUsuario(u);
        System.out.println("Usuário cadastrado: " + u);
    }

    private void cadastrarRecurso() {
        System.out.print("Tipo (livro/revista/midia): ");
        String tipo = sc.nextLine().trim().toLowerCase();
        System.out.print("Id: "); String id = sc.nextLine();
        System.out.print("Título: "); String titulo = sc.nextLine();
        System.out.print("Ano: "); int ano = Integer.parseInt(sc.nextLine());
        switch (tipo) {
            case "livro" -> {
                Livro l = new Livro(id,titulo,ano);
                l.adicionarCapitulo(new Capitulo(1, "Introdução", 10));
                l.adicionarCapitulo(new Capitulo(2, "Desenvolvimento", 30));
                l.adicionarCapitulo(new Capitulo(3, "Conclusão", 5));
                biblioteca.adicionarRecurso(l);
                System.out.println("Livro cadastrado: " + l.getTitulo());
            }
            case "revista" -> {
                System.out.print("Edição: "); String ed = sc.nextLine();
                Revista r = new Revista(id,titulo,ano,ed);
                biblioteca.adicionarRecurso(r);
                System.out.println("Revista cadastrada: " + r.getTitulo());
            }
            case "midia" -> {
                System.out.print("Tamanho (MB): "); double tam = Double.parseDouble(sc.nextLine());
                System.out.print("Tipo arquivo: "); String tf = sc.nextLine();
                MidiaDigital m = new MidiaDigital(id,titulo,ano,tam,tf);
                biblioteca.adicionarRecurso(m);
                System.out.println("Mídia digital cadastrada: " + m.getTitulo());
            }
            default -> System.out.println("Tipo inválido");
        }
    }

    private void emprestar() {
        try {
            System.out.print("Id recurso: "); String rid = sc.nextLine();
            System.out.print("Id usuário: "); String uid = sc.nextLine();
            var e = biblioteca.registrarEmprestimo(rid, uid);
            System.out.println("Emprestimo registrado: " + e);
        } catch (ItemIndisponivelException ex) {
            System.out.println("Erro: " + ex.getMessage());
        } catch (Exception ex) {
            System.out.println("Erro: " + ex.getMessage());
        }
    }

    private void devolver() {
        try {
            System.out.print("Id recurso a devolver: "); String rid = sc.nextLine();
            double multa = biblioteca.registrarDevolucao(rid);
            System.out.println("Devolução registrada. Multa: R$ " + multa);
        } catch (Exception ex) {
            System.out.println("Erro na devolução: " + ex.getMessage());
        }
    }

    private void listarRecursos() {
        List<Recurso> r = biblioteca.listarRecursos();
        System.out.println("--- Recursos ---");
        r.forEach(rr -> {
            System.out.println(rr.getDescricao());
            if (rr instanceof Livro l) {
                System.out.println("  Capítulos:");
                l.getCapitulos().forEach(c -> System.out.println("   - " + c));
            }
        });
    }

    private void listarEmprestimosAtrasados() {
        var lista = biblioteca.listarEmprestimosAtrasados();
        System.out.println("--- Empréstimos atrasados ---");
        lista.forEach(e -> System.out.println(e + " | Multa atual: R$ " + e.calcularMulta()));
    }

    private void historicoUsuario() {
        System.out.print("Id usuário: "); String uid = sc.nextLine();
        var hist = biblioteca.historicoPorUsuario(uid);
        System.out.println("--- Histórico ---");
        hist.forEach(System.out::println);
    }

    private void seed() {
        // criar um aluno, servidor, visitante e 3 recursos conforme casos de uso mínimos
        Usuario a = new Aluno("U1","Aluno Teste","0001");
        Usuario s = new Servidor("U2","Servidor Teste","0002");
        Usuario v = new Visitante("U3","Visitante Teste","0003");
        biblioteca.adicionarUsuario(a); biblioteca.adicionarUsuario(s); biblioteca.adicionarUsuario(v);
        Livro l = new Livro("R1","Java OO",2020);
        l.adicionarCapitulo(new Capitulo(1,"Intro",5)); l.adicionarCapitulo(new Capitulo(2,"OO",20)); l.adicionarCapitulo(new Capitulo(3,"Exercicios",15));
        Revista r = new Revista("R2","Revista Tech",2021,"Ed. 10");
        MidiaDigital m = new MidiaDigital("R3","Manual PDF",2019,5.2,"pdf");
        biblioteca.adicionarRecurso(l); biblioteca.adicionarRecurso(r); biblioteca.adicionarRecurso(m);
    }

    public static void main(String[] args) {
        new BibliotecaCLI().iniciar();
    }
}
