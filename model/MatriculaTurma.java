package model;

import java.util.ArrayList;
import java.util.List;

public class MatriculaTurma {

    private String dataInscr;
    private String situacao;
    private float frequencia;
    private String observacao;
    private Matricula matricula;
    private Turma turma;
    private List<ResultadoProva> resultados;

    public MatriculaTurma() {
        this.resultados = new ArrayList<>();
    }

    public MatriculaTurma(String dataInscr, String situacao, float frequencia,
                          String observacao, Matricula matricula, Turma turma) {
        this();
        this.dataInscr = dataInscr;
        this.situacao = situacao;
        this.frequencia = frequencia;
        this.observacao = observacao;
        setMatricula(matricula);
        setTurma(turma);
    }

    public void matricular() {
        this.situacao = "MATRICULADO";
        if (matricula != null) {
            matricula.adicionarMatriculaTurma(this);
        }
        if (turma != null) {
            turma.adicionarMatricula(this);
        }
        System.out.println("Aluno matriculado na turma: " + (turma != null ? turma.getCodigo() : ""));
    }

    public void desmatricular() {
        this.situacao = "DESMATRICULADO";
        setMatricula(null);
        setTurma(null);
        System.out.println("Aluno desmatriculado da turma.");
    }

    public void reprovarMatricula() {
        this.situacao = "REPROVADO";
        System.out.println("Matricula reprovada na turma: " + (turma != null ? turma.getCodigo() : ""));
    }

    public void adicionarResultado(ResultadoProva resultado) {
        if (resultado != null) {
            resultado.setMatriculaTurma(this);
        }
    }

    public void removerResultado(ResultadoProva resultado) {
        if (resultado != null && resultado.getMatriculaTurma() == this) {
            resultado.setMatriculaTurma(null);
        }
    }

    void adicionarResultadoInterno(ResultadoProva resultado) {
        if (resultado != null && !resultados.contains(resultado)) {
            resultados.add(resultado);
        }
    }

    void removerResultadoInterno(ResultadoProva resultado) {
        resultados.remove(resultado);
    }

    public String getDataInscr() { return dataInscr; }
    public void setDataInscr(String dataInscr) { this.dataInscr = dataInscr; }

    public String getSituacao() { return situacao; }
    public void setSituacao(String situacao) { this.situacao = situacao; }

    public float getFrequencia() { return frequencia; }
    public void setFrequencia(float frequencia) { this.frequencia = frequencia; }

    public String getObservacao() { return observacao; }
    public void setObservacao(String observacao) { this.observacao = observacao; }

    public Matricula getMatricula() { return matricula; }
    public void setMatricula(Matricula matricula) {
        if (this.matricula == matricula) {
            return;
        }

        Matricula anterior = this.matricula;
        this.matricula = matricula;

        if (anterior != null) {
            anterior.removerMatriculaTurmaInterna(this);
        }

        if (matricula != null) {
            matricula.adicionarMatriculaTurmaInterna(this);
        }
    }

    public Turma getTurma() { return turma; }
    public void setTurma(Turma turma) {
        if (this.turma == turma) {
            return;
        }

        Turma anterior = this.turma;
        this.turma = turma;

        if (anterior != null) {
            anterior.removerMatriculaInterna(this);
        }

        if (turma != null) {
            turma.adicionarMatriculaInterna(this);
        }
    }

    public List<ResultadoProva> getResultados() { return resultados; }
    public void setResultados(List<ResultadoProva> resultados) {
        for (ResultadoProva resultado : new ArrayList<>(this.resultados)) {
            removerResultado(resultado);
        }
        if (resultados != null) {
            for (ResultadoProva resultado : resultados) {
                adicionarResultado(resultado);
            }
        }
    }

    @Override
    public String toString() {
        return "MatriculaTurma{dataInscr='" + dataInscr + "', situacao='" + situacao
                + "', frequencia=" + frequencia + "}";
    }
}
