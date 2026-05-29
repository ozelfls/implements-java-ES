package model;

public class ResultadoProva {

    private float nota;
    private boolean presenca;
    private String data;
    private int duracao;
    private MatriculaTurma matriculaTurma;
    private Prova prova;

    public ResultadoProva() {}

    public ResultadoProva(float nota, boolean presenca, String data, int duracao) {
        this.nota = nota;
        this.presenca = presenca;
        this.data = data;
        this.duracao = duracao;
    }

    public ResultadoProva(float nota, boolean presenca, String data, int duracao,
                          MatriculaTurma matriculaTurma, Prova prova) {
        this(nota, presenca, data, duracao);
        setMatriculaTurma(matriculaTurma);
        setProva(prova);
    }

    public void registrarResultado() {
        if (matriculaTurma != null) {
            matriculaTurma.adicionarResultado(this);
        }
        if (prova != null) {
            prova.adicionarResultado(this);
        }
        System.out.println("Resultado registrado: nota=" + nota + ", presenca=" + presenca);
    }

    public void alterarResultado() {
        System.out.println("Resultado alterado: nota=" + nota);
    }

    public float getNota() { return nota; }
    public void setNota(float nota) { this.nota = nota; }

    public boolean isPresenca() { return presenca; }
    public void setPresenca(boolean presenca) { this.presenca = presenca; }

    public String getData() { return data; }
    public void setData(String data) { this.data = data; }

    public int getDuracao() { return duracao; }
    public void setDuracao(int duracao) { this.duracao = duracao; }

    public MatriculaTurma getMatriculaTurma() { return matriculaTurma; }
    public void setMatriculaTurma(MatriculaTurma matriculaTurma) {
        if (this.matriculaTurma == matriculaTurma) {
            return;
        }

        MatriculaTurma anterior = this.matriculaTurma;
        this.matriculaTurma = matriculaTurma;

        if (anterior != null) {
            anterior.removerResultadoInterno(this);
        }

        if (matriculaTurma != null) {
            matriculaTurma.adicionarResultadoInterno(this);
        }
    }

    public Prova getProva() { return prova; }
    public void setProva(Prova prova) {
        if (this.prova == prova) {
            return;
        }

        Prova anterior = this.prova;
        this.prova = prova;

        if (anterior != null) {
            anterior.removerResultadoInterno(this);
        }

        if (prova != null) {
            prova.adicionarResultadoInterno(this);
        }
    }

    @Override
    public String toString() {
        return "ResultadoProva{nota=" + nota + ", presenca=" + presenca
                + ", data='" + data + "', duracao=" + duracao + "}";
    }
}
