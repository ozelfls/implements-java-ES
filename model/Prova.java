package model;

public class Prova {

    private String codigo;
    private float peso;
    private String conteudo;
    private Turma turma;

    public Prova() {}

    public Prova(String codigo, float peso, String conteudo) {
        this.codigo = codigo;
        this.peso = peso;
        this.conteudo = conteudo;
    }

    public void cadastrar() {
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

    // Getters e Setters
    public String getCodigo() { return codigo; }
    public void setCodigo(String codigo) { this.codigo = codigo; }

    public float getPeso() { return peso; }
    public void setPeso(float peso) { this.peso = peso; }

    public String getConteudo() { return conteudo; }
    public void setConteudo(String conteudo) { this.conteudo = conteudo; }

    public Turma getTurma() { return turma; }
    public void setTurma(Turma turma) { this.turma = turma; }

    @Override
    public String toString() {
        return "Prova{codigo='" + codigo + "', peso=" + peso + "}";
    }
}
