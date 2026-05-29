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
    private List<Disciplina> disciplinasDependentes;
    private List<Turma> turmas;

    public Disciplina() {
        this.requisitos = new ArrayList<>();
        this.disciplinasDependentes = new ArrayList<>();
        this.turmas = new ArrayList<>();
    }

    public Disciplina(String nome, String codigo, int creditos, int ch,
                      String ementa, String modalidade) {
        this();
        this.nome = nome;
        this.codigo = codigo;
        this.creditos = creditos;
        this.ch = ch;
        this.ementa = ementa;
        this.modalidade = modalidade;
    }

    public void cadastrarDisciplina() {
        System.out.println("Disciplina cadastrada: " + nome);
    }

    public void alterarDisciplina() {
        System.out.println("Disciplina alterada: " + nome);
    }

    public void excluirDisciplina() {
        if (curso != null) {
            curso.removerDisciplina(this);
        }
        for (Turma turma : new ArrayList<>(turmas)) {
            removerTurma(turma);
        }
        for (Disciplina requisito : new ArrayList<>(requisitos)) {
            removerRequisito(requisito);
        }
        for (Disciplina dependente : new ArrayList<>(disciplinasDependentes)) {
            dependente.removerRequisito(this);
        }
        System.out.println("Disciplina excluida: " + nome);
    }

    public void cadastrarRequisito() {
        System.out.println("Requisitos cadastrados para disciplina: " + nome);
    }

    public void cadastrarRequisito(Disciplina disciplina) {
        if (disciplina != null && disciplina != this && !requisitos.contains(disciplina)) {
            requisitos.add(disciplina);
            disciplina.adicionarDependenteInterno(this);
            System.out.println("Requisito adicionado: " + disciplina.getNome() + " para " + nome);
        }
    }

    public void removerRequisito(Disciplina disciplina) {
        if (disciplina != null && requisitos.remove(disciplina)) {
            disciplina.removerDependenteInterno(this);
        }
    }

    private void adicionarDependenteInterno(Disciplina disciplina) {
        if (disciplina != null && !disciplinasDependentes.contains(disciplina)) {
            disciplinasDependentes.add(disciplina);
        }
    }

    private void removerDependenteInterno(Disciplina disciplina) {
        disciplinasDependentes.remove(disciplina);
    }

    public void adicionarTurma(Turma turma) {
        if (turma != null) {
            turma.setDisciplina(this);
        }
    }

    public void removerTurma(Turma turma) {
        if (turma != null && turma.getDisciplina() == this) {
            turma.setDisciplina(null);
        }
    }

    void adicionarTurmaInterna(Turma turma) {
        if (turma != null && !turmas.contains(turma)) {
            turmas.add(turma);
        }
    }

    void removerTurmaInterna(Turma turma) {
        turmas.remove(turma);
    }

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
    public void setCurso(Curso curso) {
        if (this.curso == curso) {
            return;
        }

        Curso anterior = this.curso;
        this.curso = curso;

        if (anterior != null) {
            anterior.removerDisciplinaInterna(this);
        }

        if (curso != null) {
            curso.adicionarDisciplinaInterna(this);
        }
    }

    public List<Disciplina> getRequisitos() { return requisitos; }
    public void setRequisitos(List<Disciplina> requisitos) {
        for (Disciplina requisito : new ArrayList<>(this.requisitos)) {
            removerRequisito(requisito);
        }
        if (requisitos != null) {
            for (Disciplina requisito : requisitos) {
                cadastrarRequisito(requisito);
            }
        }
    }

    public List<Disciplina> getDisciplinasDependentes() { return disciplinasDependentes; }

    public List<Turma> getTurmas() { return turmas; }
    public void setTurmas(List<Turma> turmas) {
        for (Turma turma : new ArrayList<>(this.turmas)) {
            removerTurma(turma);
        }
        if (turmas != null) {
            for (Turma turma : turmas) {
                adicionarTurma(turma);
            }
        }
    }

    @Override
    public String toString() {
        return "Disciplina{nome='" + nome + "', codigo='" + codigo
                + "', creditos=" + creditos + "}";
    }
}
