package model;

public class Curso {

    private String nome;
    private String codigo;
    private int chTotal;
    private int prevTermino;
    private int limiteConclusao;
    private Professor coordenador;

    public Curso() {}

    public Curso(String nome, String codigo, int chTotal, int prevTermino, int limiteConclusao) {
        this.nome = nome;
        this.codigo = codigo;
        this.chTotal = chTotal;
        this.prevTermino = prevTermino;
        this.limiteConclusao = limiteConclusao;
    }

    public void cadastrar() {
        System.out.println("Curso cadastrado: " + nome);
    }

    public void alterar() {
        System.out.println("Curso alterado: " + nome);
    }

    public void excluir() {
        System.out.println("Curso excluído: " + nome);
    }

    public void definirCoordenador(Professor professor) {
        this.coordenador = professor;
        System.out.println("Coordenador do curso " + nome + " definido: " + professor.getNome());
    }

    // Getters e Setters
    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public String getCodigo() { return codigo; }
    public void setCodigo(String codigo) { this.codigo = codigo; }

    public int getChTotal() { return chTotal; }
    public void setChTotal(int chTotal) { this.chTotal = chTotal; }

    public int getPrevTermino() { return prevTermino; }
    public void setPrevTermino(int prevTermino) { this.prevTermino = prevTermino; }

    public int getLimiteConclusao() { return limiteConclusao; }
    public void setLimiteConclusao(int limiteConclusao) { this.limiteConclusao = limiteConclusao; }

    public Professor getCoordenador() { return coordenador; }
    public void setCoordenador(Professor coordenador) { this.coordenador = coordenador; }

    @Override
    public String toString() {
        return "Curso{nome='" + nome + "', codigo='" + codigo + "'}";
    }
}
