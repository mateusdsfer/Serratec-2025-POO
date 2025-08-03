public class Assistente extends Funcionario{
    protected double adicional;

    public Assistente(String nome, double salario, String cpf, double adicional) {
        super(nome,salario,cpf);
        this.adicional = adicional;
    }

    @Override
    public String toString() {
        return "Assistante" + nome + "\ncpf: " + cpf + "\nAdicional: " + adicional + "\n";
    }

    @Override
    public void reajuste(double valor) {
        salario = salario + salario * valor / 100;
    }
}
