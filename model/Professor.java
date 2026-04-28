package model;

public class Professor extends Pessoa {

    private String registro;
    private String titulacao;
    private String regimeTrabalho;

    public Professor() {}

    public Professor(String nome, String cpf, String email, String telefone,
                     String dtNascimento, String endereco,
                     String registro, String titulacao, String regimeTrabalho) {
        super(nome, cpf, email, telefone, dtNascimento, endereco);
        this.registro = registro;
        this.titulacao = titulacao;
        this.regimeTrabalho = regimeTrabalho;
    }

    public void darLicenca() {
        System.out.println("Licença concedida ao professor: " + getNome());
    }

    public void voltarDeLicenca() {
        System.out.println("Professor " + getNome() + " voltou de licença.");
    }

    // Getters e Setters
    public String getRegistro() { return registro; }
    public void setRegistro(String registro) { this.registro = registro; }

    public String getTitulacao() { return titulacao; }
    public void setTitulacao(String titulacao) { this.titulacao = titulacao; }

    public String getRegimeTrabalho() { return regimeTrabalho; }
    public void setRegimeTrabalho(String regimeTrabalho) { this.regimeTrabalho = regimeTrabalho; }

    @Override
    public String toString() {
        return "Professor{nome='" + getNome() + "', registro='" + registro + "', titulacao='" + titulacao + "'}";
    }
}
