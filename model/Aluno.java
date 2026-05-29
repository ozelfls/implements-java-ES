package model;

import java.util.ArrayList;
import java.util.List;

public class Aluno extends Pessoa {

    private String necEspeciais;
    private List<Matricula> matriculas;

    public Aluno() {
        this.matriculas = new ArrayList<>();
    }

    public Aluno(String nome, String cpf, String email, String telefone,
                 String dtNascimento, String endereco, String necEspeciais) {
        super(nome, cpf, email, telefone, dtNascimento, endereco);
        this.necEspeciais = necEspeciais;
        this.matriculas = new ArrayList<>();
    }

    public void matricularEmCurso() {
        System.out.println("Aluno " + getNome() + " matriculado em curso.");
    }

    public Matricula matricularEmCurso(int id, String turno, Curso curso) {
        Matricula matricula = new Matricula(id, turno, this, curso);
        System.out.println("Aluno " + getNome() + " matriculado no curso "
                + (curso != null ? curso.getNome() : "") + ".");
        return matricula;
    }

    public void adicionarMatricula(Matricula matricula) {
        if (matricula != null) {
            matricula.setAluno(this);
        }
    }

    public void removerMatricula(Matricula matricula) {
        if (matricula != null && matricula.getAluno() == this) {
            matricula.setAluno(null);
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

    public String getNecEspeciais() { return necEspeciais; }
    public void setNecEspeciais(String necEspeciais) { this.necEspeciais = necEspeciais; }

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
        return "Aluno{nome='" + getNome() + "', necEspeciais='" + necEspeciais + "'}";
    }
}
