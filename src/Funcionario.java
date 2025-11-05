import java.util.ArrayList;

public class Funcionario {
    private String nome;
    private String cpf;
    private double salario;
    private String dataNascimento;

    public Funcionario(String nome, String cpf, double salario, String dataNascimento) {
        this.nome = nome;
        this.cpf = cpf;
        this.salario = salario;
        this.dataNascimento = dataNascimento;
    }
    public static ArrayList<Funcionario> getFuncionarios(){
        ArrayList<Funcionario> funcionarios = new ArrayList<>();
        return funcionarios;
    }
    public String getNome() {
        return nome;
    }
    public String getCpf() {
        return cpf;
    }
    public double getSalario() {
        return salario;
    }
    public String getDataNascimento() {
        return dataNascimento;
    }
    public String toString(){
        return String.format("Funcionario[Nome: %s, CPF: %s, Salário: R$ %.2f]", nome, cpf, salario);
    }
}
