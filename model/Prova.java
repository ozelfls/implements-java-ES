package model;

import java.util.ArrayList;
import java.util.List;

public class Prova {

    private String codigo;
    private float peso;
    private String conteudo;
    private Turma turma;
    private List<ResultadoProva> resultados;

    public Prova() {
        this.resultados = new ArrayList<>();
    }

    public Prova(String codigo, float peso, String conteudo) {
        this();
        this.codigo = codigo;
        this.peso = peso;
        this.conteudo = conteudo;
    }

    public Prova(String codigo, float peso, String conteudo, Turma turma) {
        this(codigo, peso, conteudo);
        setTurma(turma);
    }

    public void cadastrar() {
        if (turma != null) {
            turma.adicionarProva(this);
        }
        System.out.println("Prova cadastrada: " + codigo);
    }

    public void reprovar() {
        System.out.println("Prova " + codigo + " marcada como reprovada.");
    }

    public void aprovar() {
        System.out.println("Prova " + codigo + " aprovada.");
    }

    public void corrigir() {
        System.out.println("Prova " + codigo + " corrigida.");
    }

    public void adicionarResultado(ResultadoProva resultado) {
        if (resultado != null) {
            resultado.setProva(this);
        }
    }

    public void removerResultado(ResultadoProva resultado) {
        if (resultado != null && resultado.getProva() == this) {
            resultado.setProva(null);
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

    public String getCodigo() { return codigo; }
    public void setCodigo(String codigo) { this.codigo = codigo; }

    public float getPeso() { return peso; }
    public void setPeso(float peso) { this.peso = peso; }

    public String getConteudo() { return conteudo; }
    public void setConteudo(String conteudo) { this.conteudo = conteudo; }

    public Turma getTurma() { return turma; }
    public void setTurma(Turma turma) {
        if (this.turma == turma) {
            return;
        }

        Turma anterior = this.turma;
        this.turma = turma;

        if (anterior != null) {
            anterior.removerProvaInterna(this);
        }

        if (turma != null) {
            turma.adicionarProvaInterna(this);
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
        return "Prova{codigo='" + codigo + "', peso=" + peso + "}";
    }
}
