package model;

public class Matricula {

    private int id;
    private String turno;
    private Aluno aluno;

    public Matricula() {}

    public Matricula(int id, String turno, Aluno aluno) {
        this.id = id;
        this.turno = turno;
        this.aluno = aluno;
    }

    public void alterarTurno(String novoTurno) {
        this.turno = novoTurno;
        System.out.println("Turno da matrícula " + id + " alterado para: " + novoTurno);
    }

    public void trancarMatricula() {
        System.out.println("Matrícula " + id + " trancada.");
    }

    public void destrancarMatricula() {
        System.out.println("Matrícula " + id + " destrancada.");
    }

    // Getters e Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getTurno() { return turno; }
    public void setTurno(String turno) { this.turno = turno; }

    public Aluno getAluno() { return aluno; }
    public void setAluno(Aluno aluno) { this.aluno = aluno; }

    @Override
    public String toString() {
        return "Matricula{id=" + id + ", turno='" + turno + "'}";
    }
}
