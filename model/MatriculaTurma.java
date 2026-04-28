package model;

public class MatriculaTurma {

    private String dataInscr;
    private String situacao;
    private float frequencia;
    private String observacao;
    private Matricula matricula;
    private Turma turma;

    public MatriculaTurma() {}

    public MatriculaTurma(String dataInscr, String situacao, float frequencia,
                          String observacao, Matricula matricula, Turma turma) {
        this.dataInscr = dataInscr;
        this.situacao = situacao;
        this.frequencia = frequencia;
        this.observacao = observacao;
        this.matricula = matricula;
        this.turma = turma;
    }

    public void matricular() {
        System.out.println("Aluno matriculado na turma: " + turma.getCodigo());
    }

    public void desmatricular() {
        System.out.println("Aluno desmatriculado da turma: " + turma.getCodigo());
    }

    public void reprovarMatricula() {
        this.situacao = "REPROVADO";
        System.out.println("Matrícula reprovada na turma: " + turma.getCodigo());
    }

    // Getters e Setters
    public String getDataInscr() { return dataInscr; }
    public void setDataInscr(String dataInscr) { this.dataInscr = dataInscr; }

    public String getSituacao() { return situacao; }
    public void setSituacao(String situacao) { this.situacao = situacao; }

    public float getFrequencia() { return frequencia; }
    public void setFrequencia(float frequencia) { this.frequencia = frequencia; }

    public String getObservacao() { return observacao; }
    public void setObservacao(String observacao) { this.observacao = observacao; }

    public Matricula getMatricula() { return matricula; }
    public void setMatricula(Matricula matricula) { this.matricula = matricula; }

    public Turma getTurma() { return turma; }
    public void setTurma(Turma turma) { this.turma = turma; }

    @Override
    public String toString() {
        return "MatriculaTurma{dataInscr='" + dataInscr + "', situacao='" + situacao
                + "', frequencia=" + frequencia + "}";
    }
}
