package model;

public abstract class Pessoa {

    private String nome;
    private String cpf;
    private String email;
    private String telefone;
    private String dtNascimento;
    private String endereco;

    public Pessoa() {}

    public Pessoa(String nome, String cpf, String email, String telefone,
                  String dtNascimento, String endereco) {
        this.nome = nome;
        this.cpf = cpf;
        this.email = email;
        this.telefone = telefone;
        this.dtNascimento = dtNascimento;
        this.endereco = endereco;
    }

    public void cadastrar() {
        System.out.println("Pessoa cadastrada: " + nome);
    }

    public void alterar() {
        System.out.println("Pessoa alterada: " + nome);
    }

    // Getters e Setters
    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public String getCpf() { return cpf; }
    public void setCpf(String cpf) { this.cpf = cpf; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getTelefone() { return telefone; }
    public void setTelefone(String telefone) { this.telefone = telefone; }

    public String getDtNascimento() { return dtNascimento; }
    public void setDtNascimento(String dtNascimento) { this.dtNascimento = dtNascimento; }

    public String getEndereco() { return endereco; }
    public void setEndereco(String endereco) { this.endereco = endereco; }

    @Override
    public String toString() {
        return "Pessoa{nome='" + nome + "', cpf='" + cpf + "'}";
    }
}
