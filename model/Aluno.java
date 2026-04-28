package model;

public class Aluno extends Pessoa {

    private String necEspeciais;

    public Aluno() {}

    public Aluno(String nome, String cpf, String email, String telefone,
                 String dtNascimento, String endereco, String necEspeciais) {
        super(nome, cpf, email, telefone, dtNascimento, endereco);
        this.necEspeciais = necEspeciais;
    }

    public void matricularEmCurso() {
        System.out.println("Aluno " + getNome() + " matriculado em curso.");
    }

    // Getter e Setter
    public String getNecEspeciais() { return necEspeciais; }
    public void setNecEspeciais(String necEspeciais) { this.necEspeciais = necEspeciais; }

    @Override
    public String toString() {
        return "Aluno{nome='" + getNome() + "', necEspeciais='" + necEspeciais + "'}";
    }
}
