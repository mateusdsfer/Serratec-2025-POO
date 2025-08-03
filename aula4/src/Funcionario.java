public abstract class Funcionario {
    protected String nome;
    protected double salario;
    protected String cpf;

    public Funcionario(String nome, double salario, String cpf) {
        super();
        this.nome = nome;
        this.salario = salario;
        this.cpf = cpf;
    }

    @Override
    public String toString() {
        return "Funcionario" + nome + "\nSalario: " + salario + "\nCPF: " + cpf ;
    }

    public abstract void reajuste(double valor);
}
