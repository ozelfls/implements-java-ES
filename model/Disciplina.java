package model;

import java.util.ArrayList;
import java.util.List;

public class Disciplina {

    private String nome;
    private String codigo;
    private int creditos;
    private int ch;
    private String ementa;
    private String modalidade;
    private Curso curso;
    private List<Disciplina> requisitos;

    public Disciplina() {
        this.requisitos = new ArrayList<>();
    }

    public Disciplina(String nome, String codigo, int creditos, int ch,
                      String ementa, String modalidade) {
        this.nome = nome;
        this.codigo = codigo;
        this.creditos = creditos;
        this.ch = ch;
        this.ementa = ementa;
        this.modalidade = modalidade;
        this.requisitos = new ArrayList<>();
    }

    public void cadastrarDisciplina() {
        System.out.println("Disciplina cadastrada: " + nome);
    }

    public void alterarDisciplina() {
        System.out.println("Disciplina alterada: " + nome);
    }

    public void excluirDisciplina() {
        System.out.println("Disciplina excluída: " + nome);
    }

    public void cadastrarRequisito(Disciplina disciplina) {
        this.requisitos.add(disciplina);
        System.out.println("Requisito adicionado: " + disciplina.getNome() + " para " + nome);
    }

    // Getters e Setters
    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public String getCodigo() { return codigo; }
    public void setCodigo(String codigo) { this.codigo = codigo; }

    public int getCreditos() { return creditos; }
    public void setCreditos(int creditos) { this.creditos = creditos; }

    public int getCh() { return ch; }
    public void setCh(int ch) { this.ch = ch; }

    public String getEmenta() { return ementa; }
    public void setEmenta(String ementa) { this.ementa = ementa; }

    public String getModalidade() { return modalidade; }
    public void setModalidade(String modalidade) { this.modalidade = modalidade; }

    public Curso getCurso() { return curso; }
    public void setCurso(Curso curso) { this.curso = curso; }

    public List<Disciplina> getRequisitos() { return requisitos; }
    public void setRequisitos(List<Disciplina> requisitos) { this.requisitos = requisitos; }

    @Override
    public String toString() {
        return "Disciplina{nome='" + nome + "', codigo='" + codigo + "', creditos=" + creditos + "}";
    }
}
