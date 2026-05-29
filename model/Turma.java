package model;

import java.util.ArrayList;
import java.util.List;

public class Turma {

    private String codigo;
    private String hora;
    private int vagas;
    private String semestre;
    private int ano;
    private String turno;
    private String sala;
    private Professor professor;
    private Disciplina disciplina;
    private List<MatriculaTurma> matriculas;
    private List<Prova> provas;

    public Turma() {
        this.matriculas = new ArrayList<>();
        this.provas = new ArrayList<>();
    }

    public Turma(String codigo, String hora, int vagas, String semestre,
                 int ano, String turno, String sala) {
        this();
        this.codigo = codigo;
        this.hora = hora;
        this.vagas = vagas;
        this.semestre = semestre;
        this.ano = ano;
        this.turno = turno;
        this.sala = sala;
    }

    public void cadastrarTurma() {
        System.out.println("Turma cadastrada: " + codigo);
    }

    public void cadastrarSala() {
        System.out.println("Sala cadastrada para turma: " + codigo);
    }

    public void cadastrarProfessor() {
        if (professor != null) {
            System.out.println("Professor " + professor.getNome() + " cadastrado na turma " + codigo);
        }
    }

    public void cadastrarProfessor(Professor professor) {
        setProfessor(professor);
        cadastrarProfessor();
    }

    public void alterarTurma() {
        System.out.println("Turma alterada: " + codigo);
    }

    public void alterarSala() {
        System.out.println("Sala da turma " + codigo + " alterada.");
    }

    public void alterarProfessor() {
        cadastrarProfessor();
    }

    public void alterarProfessor(Professor professor) {
        setProfessor(professor);
        System.out.println("Professor da turma " + codigo + " alterado.");
    }

    public void excluirTurma() {
        for (MatriculaTurma matricula : new ArrayList<>(matriculas)) {
            removerMatricula(matricula);
        }
        for (Prova prova : new ArrayList<>(provas)) {
            removerProva(prova);
        }
        setProfessor(null);
        setDisciplina(null);
        System.out.println("Turma excluida: " + codigo);
    }

    public void excluirSala() {
        this.sala = null;
        System.out.println("Sala removida da turma: " + codigo);
    }

    public void excluirProfessor() {
        setProfessor(null);
        System.out.println("Professor removido da turma: " + codigo);
    }

    public void iniciarTurma() {
        System.out.println("Turma iniciada: " + codigo);
    }

    public void encerrarTurma() {
        System.out.println("Turma encerrada: " + codigo);
    }

    public void adicionarMatricula(MatriculaTurma matricula) {
        if (matricula != null) {
            matricula.setTurma(this);
        }
    }

    public void removerMatricula(MatriculaTurma matricula) {
        if (matricula != null && matricula.getTurma() == this) {
            matricula.setTurma(null);
        }
    }

    void adicionarMatriculaInterna(MatriculaTurma matricula) {
        if (matricula != null && !matriculas.contains(matricula)) {
            matriculas.add(matricula);
        }
    }

    void removerMatriculaInterna(MatriculaTurma matricula) {
        matriculas.remove(matricula);
    }

    public void adicionarProva(Prova prova) {
        if (prova != null) {
            prova.setTurma(this);
        }
    }

    public void removerProva(Prova prova) {
        if (prova != null && prova.getTurma() == this) {
            prova.setTurma(null);
        }
    }

    void adicionarProvaInterna(Prova prova) {
        if (prova != null && !provas.contains(prova)) {
            provas.add(prova);
        }
    }

    void removerProvaInterna(Prova prova) {
        provas.remove(prova);
    }

    public String getCodigo() { return codigo; }
    public void setCodigo(String codigo) { this.codigo = codigo; }

    public String getHora() { return hora; }
    public void setHora(String hora) { this.hora = hora; }

    public int getVagas() { return vagas; }
    public void setVagas(int vagas) { this.vagas = vagas; }

    public String getSemestre() { return semestre; }
    public void setSemestre(String semestre) { this.semestre = semestre; }

    public int getAno() { return ano; }
    public void setAno(int ano) { this.ano = ano; }

    public String getTurno() { return turno; }
    public void setTurno(String turno) { this.turno = turno; }

    public String getSala() { return sala; }
    public void setSala(String sala) { this.sala = sala; }

    public Professor getProfessor() { return professor; }
    public void setProfessor(Professor professor) {
        if (this.professor == professor) {
            return;
        }

        Professor anterior = this.professor;
        this.professor = professor;

        if (anterior != null) {
            anterior.removerTurmaInterna(this);
        }

        if (professor != null) {
            professor.adicionarTurmaInterna(this);
        }
    }

    public Disciplina getDisciplina() { return disciplina; }
    public void setDisciplina(Disciplina disciplina) {
        if (this.disciplina == disciplina) {
            return;
        }

        Disciplina anterior = this.disciplina;
        this.disciplina = disciplina;

        if (anterior != null) {
            anterior.removerTurmaInterna(this);
        }

        if (disciplina != null) {
            disciplina.adicionarTurmaInterna(this);
        }
    }

    public List<MatriculaTurma> getMatriculas() { return matriculas; }
    public void setMatriculas(List<MatriculaTurma> matriculas) {
        for (MatriculaTurma matricula : new ArrayList<>(this.matriculas)) {
            removerMatricula(matricula);
        }
        if (matriculas != null) {
            for (MatriculaTurma matricula : matriculas) {
                adicionarMatricula(matricula);
            }
        }
    }

    public List<Prova> getProvas() { return provas; }
    public void setProvas(List<Prova> provas) {
        for (Prova prova : new ArrayList<>(this.provas)) {
            removerProva(prova);
        }
        if (provas != null) {
            for (Prova prova : provas) {
                adicionarProva(prova);
            }
        }
    }

    @Override
    public String toString() {
        return "Turma{codigo='" + codigo + "', semestre='" + semestre + "', ano=" + ano + "}";
    }
}
