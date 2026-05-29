package model;

import java.util.ArrayList;
import java.util.List;

public class Matricula {

    private int id;
    private String turno;
    private Aluno aluno;
    private Curso curso;
    private List<MatriculaTurma> matriculasTurma;

    public Matricula() {
        this.matriculasTurma = new ArrayList<>();
    }

    public Matricula(int id, String turno, Aluno aluno) {
        this(id, turno, aluno, null);
    }

    public Matricula(int id, String turno, Aluno aluno, Curso curso) {
        this();
        this.id = id;
        this.turno = turno;
        setAluno(aluno);
        setCurso(curso);
    }

    public void alterarTurno() {
        System.out.println("Turno da matricula " + id + ": " + turno);
    }

    public void alterarTurno(String novoTurno) {
        this.turno = novoTurno;
        System.out.println("Turno da matricula " + id + " alterado para: " + novoTurno);
    }

    public void trancarMatricula() {
        System.out.println("Matricula " + id + " trancada.");
    }

    public void destrancarMatricula() {
        System.out.println("Matricula " + id + " destrancada.");
    }

    public MatriculaTurma matricularEmTurma(Turma turma, String dataInscr) {
        MatriculaTurma matriculaTurma = new MatriculaTurma(dataInscr, "MATRICULADO", 0.0f, null, this, turma);
        System.out.println("Matricula " + id + " vinculada a turma "
                + (turma != null ? turma.getCodigo() : "") + ".");
        return matriculaTurma;
    }

    public void adicionarMatriculaTurma(MatriculaTurma matriculaTurma) {
        if (matriculaTurma != null) {
            matriculaTurma.setMatricula(this);
        }
    }

    public void removerMatriculaTurma(MatriculaTurma matriculaTurma) {
        if (matriculaTurma != null && matriculaTurma.getMatricula() == this) {
            matriculaTurma.setMatricula(null);
        }
    }

    void adicionarMatriculaTurmaInterna(MatriculaTurma matriculaTurma) {
        if (matriculaTurma != null && !matriculasTurma.contains(matriculaTurma)) {
            matriculasTurma.add(matriculaTurma);
        }
    }

    void removerMatriculaTurmaInterna(MatriculaTurma matriculaTurma) {
        matriculasTurma.remove(matriculaTurma);
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getTurno() { return turno; }
    public void setTurno(String turno) { this.turno = turno; }

    public Aluno getAluno() { return aluno; }
    public void setAluno(Aluno aluno) {
        if (this.aluno == aluno) {
            return;
        }

        Aluno anterior = this.aluno;
        this.aluno = aluno;

        if (anterior != null) {
            anterior.removerMatriculaInterna(this);
        }

        if (aluno != null) {
            aluno.adicionarMatriculaInterna(this);
        }
    }

    public Curso getCurso() { return curso; }
    public void setCurso(Curso curso) {
        if (this.curso == curso) {
            return;
        }

        Curso anterior = this.curso;
        this.curso = curso;

        if (anterior != null) {
            anterior.removerMatriculaInterna(this);
        }

        if (curso != null) {
            curso.adicionarMatriculaInterna(this);
        }
    }

    public List<MatriculaTurma> getMatriculasTurma() { return matriculasTurma; }
    public void setMatriculasTurma(List<MatriculaTurma> matriculasTurma) {
        for (MatriculaTurma matriculaTurma : new ArrayList<>(this.matriculasTurma)) {
            removerMatriculaTurma(matriculaTurma);
        }
        if (matriculasTurma != null) {
            for (MatriculaTurma matriculaTurma : matriculasTurma) {
                adicionarMatriculaTurma(matriculaTurma);
            }
        }
    }

    @Override
    public String toString() {
        return "Matricula{id=" + id + ", turno='" + turno + "'}";
    }
}
