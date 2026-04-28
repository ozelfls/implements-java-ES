package model;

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

    public Turma() {}

    public Turma(String codigo, String hora, int vagas, String semestre,
                 int ano, String turno, String sala) {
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

    public void cadastrarProfessor(Professor professor) {
        this.professor = professor;
        System.out.println("Professor " + professor.getNome() + " cadastrado na turma " + codigo);
    }

    public void alterarTurma() {
        System.out.println("Turma alterada: " + codigo);
    }

    public void alterarSala() {
        System.out.println("Sala da turma " + codigo + " alterada.");
    }

    public void alterarProfessor(Professor professor) {
        this.professor = professor;
        System.out.println("Professor da turma " + codigo + " alterado.");
    }

    public void excluirTurma() {
        System.out.println("Turma excluída: " + codigo);
    }

    public void excluirSala() {
        System.out.println("Sala removida da turma: " + codigo);
    }

    public void excluirProfessor() {
        this.professor = null;
        System.out.println("Professor removido da turma: " + codigo);
    }

    public void iniciarTurma() {
        System.out.println("Turma iniciada: " + codigo);
    }

    public void encerrarTurma() {
        System.out.println("Turma encerrada: " + codigo);
    }

    // Getters e Setters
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
    public void setProfessor(Professor professor) { this.professor = professor; }

    public Disciplina getDisciplina() { return disciplina; }
    public void setDisciplina(Disciplina disciplina) { this.disciplina = disciplina; }

    @Override
    public String toString() {
        return "Turma{codigo='" + codigo + "', semestre='" + semestre + "', ano=" + ano + "}";
    }
}
