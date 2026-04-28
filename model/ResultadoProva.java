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

    public void registrarResultado() {
        System.out.println("Resultado registrado: nota=" + nota + ", presença=" + presenca);
    }

    public void alterarResultado() {
        System.out.println("Resultado alterado: nota=" + nota);
    }

    // Getters e Setters
    public float getNota() { return nota; }
    public void setNota(float nota) { this.nota = nota; }

    public boolean isPresenca() { return presenca; }
    public void setPresenca(boolean presenca) { this.presenca = presenca; }

    public String getData() { return data; }
    public void setData(String data) { this.data = data; }

    public int getDuracao() { return duracao; }
    public void setDuracao(int duracao) { this.duracao = duracao; }

    public MatriculaTurma getMatriculaTurma() { return matriculaTurma; }
    public void setMatriculaTurma(MatriculaTurma matriculaTurma) { this.matriculaTurma = matriculaTurma; }

    public Prova getProva() { return prova; }
    public void setProva(Prova prova) { this.prova = prova; }

    @Override
    public String toString() {
        return "ResultadoProva{nota=" + nota + ", presenca=" + presenca
                + ", data='" + data + "', duracao=" + duracao + "}";
    }
}
