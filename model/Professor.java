package model;

import java.util.ArrayList;
import java.util.List;

public class Professor extends Pessoa {

    private String registro;
    private String titulacao;
    private String regimeTrabalho;
    private Curso cursoCoordenado;
    private List<Turma> turmas;

    public Professor() {
        this.turmas = new ArrayList<>();
    }

    public Professor(String nome, String cpf, String email, String telefone,
                     String dtNascimento, String endereco,
                     String registro, String titulacao, String regimeTrabalho) {
        super(nome, cpf, email, telefone, dtNascimento, endereco);
        this.registro = registro;
        this.titulacao = titulacao;
        this.regimeTrabalho = regimeTrabalho;
        this.turmas = new ArrayList<>();
    }

    public void darLicenca() {
        System.out.println("Licenca concedida ao professor: " + getNome());
    }

    public void voltarDeLicenca() {
        System.out.println("Professor " + getNome() + " voltou de licenca.");
    }

    public void adicionarTurma(Turma turma) {
        if (turma != null) {
            turma.setProfessor(this);
        }
    }

    public void removerTurma(Turma turma) {
        if (turma != null && turma.getProfessor() == this) {
            turma.setProfessor(null);
        }
    }

    void adicionarTurmaInterna(Turma turma) {
        if (turma != null && !turmas.contains(turma)) {
            turmas.add(turma);
        }
    }

    void removerTurmaInterna(Turma turma) {
        turmas.remove(turma);
    }

    public String getRegistro() { return registro; }
    public void setRegistro(String registro) { this.registro = registro; }

    public String getTitulacao() { return titulacao; }
    public void setTitulacao(String titulacao) { this.titulacao = titulacao; }

    public String getRegimeTrabalho() { return regimeTrabalho; }
    public void setRegimeTrabalho(String regimeTrabalho) { this.regimeTrabalho = regimeTrabalho; }

    public Curso getCursoCoordenado() { return cursoCoordenado; }
    public void setCursoCoordenado(Curso cursoCoordenado) {
        if (this.cursoCoordenado == cursoCoordenado) {
            return;
        }

        Curso anterior = this.cursoCoordenado;
        this.cursoCoordenado = cursoCoordenado;

        if (anterior != null && anterior.getCoordenador() == this) {
            anterior.setCoordenador(null);
        }

        if (cursoCoordenado != null && cursoCoordenado.getCoordenador() != this) {
            cursoCoordenado.setCoordenador(this);
        }
    }

    public List<Turma> getTurmas() { return turmas; }
    public void setTurmas(List<Turma> turmas) {
        for (Turma turma : new ArrayList<>(this.turmas)) {
            removerTurma(turma);
        }
        if (turmas != null) {
            for (Turma turma : turmas) {
                adicionarTurma(turma);
            }
        }
    }

    @Override
    public String toString() {
        return "Professor{nome='" + getNome() + "', registro='" + registro
                + "', titulacao='" + titulacao + "'}";
    }
}
