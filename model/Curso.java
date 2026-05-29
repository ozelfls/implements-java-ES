package model;

import java.util.ArrayList;
import java.util.List;

public class Curso {

    private String nome;
    private String codigo;
    private int chTotal;
    private int prev_termino;
    private int limite_conclusao;
    private Professor coordenador;
    private List<Disciplina> disciplinas;
    private List<Matricula> matriculas;

    public Curso() {
        this.disciplinas = new ArrayList<>();
        this.matriculas = new ArrayList<>();
    }

    public Curso(String nome, String codigo, int chTotal, int prevTermino, int limiteConclusao) {
        this();
        this.nome = nome;
        this.codigo = codigo;
        this.chTotal = chTotal;
        this.prev_termino = prevTermino;
        this.limite_conclusao = limiteConclusao;
    }

    public void cadastrar() {
        System.out.println("Curso cadastrado: " + nome);
    }

    public void alterar() {
        System.out.println("Curso alterado: " + nome);
    }

    public void excluir() {
        for (Disciplina disciplina : new ArrayList<>(disciplinas)) {
            removerDisciplina(disciplina);
        }
        for (Matricula matricula : new ArrayList<>(matriculas)) {
            removerMatricula(matricula);
        }
        setCoordenador(null);
        System.out.println("Curso excluido: " + nome);
    }

    public void definirCoordenador() {
        if (coordenador != null) {
            System.out.println("Coordenador do curso " + nome + ": " + coordenador.getNome());
        }
    }

    public void definirCoordenador(Professor professor) {
        setCoordenador(professor);
        if (professor != null) {
            System.out.println("Coordenador do curso " + nome + " definido: " + professor.getNome());
        }
    }

    public void adicionarDisciplina(Disciplina disciplina) {
        if (disciplina != null) {
            disciplina.setCurso(this);
        }
    }

    public void removerDisciplina(Disciplina disciplina) {
        if (disciplina != null && disciplina.getCurso() == this) {
            disciplina.setCurso(null);
        }
    }

    void adicionarDisciplinaInterna(Disciplina disciplina) {
        if (disciplina != null && !disciplinas.contains(disciplina)) {
            disciplinas.add(disciplina);
        }
    }

    void removerDisciplinaInterna(Disciplina disciplina) {
        disciplinas.remove(disciplina);
    }

    public void adicionarMatricula(Matricula matricula) {
        if (matricula != null) {
            matricula.setCurso(this);
        }
    }

    public void removerMatricula(Matricula matricula) {
        if (matricula != null && matricula.getCurso() == this) {
            matricula.setCurso(null);
        }
    }

    void adicionarMatriculaInterna(Matricula matricula) {
        if (matricula != null && !matriculas.contains(matricula)) {
            matriculas.add(matricula);
        }
    }

    void removerMatriculaInterna(Matricula matricula) {
        matriculas.remove(matricula);
    }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public String getCodigo() { return codigo; }
    public void setCodigo(String codigo) { this.codigo = codigo; }

    public int getChTotal() { return chTotal; }
    public void setChTotal(int chTotal) { this.chTotal = chTotal; }

    public int getPrevTermino() { return prev_termino; }
    public void setPrevTermino(int prevTermino) { this.prev_termino = prevTermino; }

    public int getLimiteConclusao() { return limite_conclusao; }
    public void setLimiteConclusao(int limiteConclusao) { this.limite_conclusao = limiteConclusao; }

    public Professor getCoordenador() { return coordenador; }
    public void setCoordenador(Professor coordenador) {
        if (this.coordenador == coordenador) {
            return;
        }

        Professor anterior = this.coordenador;
        this.coordenador = coordenador;

        if (anterior != null && anterior.getCursoCoordenado() == this) {
            anterior.setCursoCoordenado(null);
        }

        if (coordenador != null && coordenador.getCursoCoordenado() != this) {
            coordenador.setCursoCoordenado(this);
        }
    }

    public List<Disciplina> getDisciplinas() { return disciplinas; }
    public void setDisciplinas(List<Disciplina> disciplinas) {
        for (Disciplina disciplina : new ArrayList<>(this.disciplinas)) {
            removerDisciplina(disciplina);
        }
        if (disciplinas != null) {
            for (Disciplina disciplina : disciplinas) {
                adicionarDisciplina(disciplina);
            }
        }
    }

    public List<Matricula> getMatriculas() { return matriculas; }
    public void setMatriculas(List<Matricula> matriculas) {
        for (Matricula matricula : new ArrayList<>(this.matriculas)) {
            removerMatricula(matricula);
        }
        if (matriculas != null) {
            for (Matricula matricula : matriculas) {
                adicionarMatricula(matricula);
            }
        }
    }

    @Override
    public String toString() {
        return "Curso{nome='" + nome + "', codigo='" + codigo + "'}";
    }
}
