public class Gerente extends Funcionario {
    private String nivel;

    public Gerente(String nome, String cpf, double salario, String nivel) {
        super(nome,salario,cpf);
        this.nivel = nivel;
    }

    @Override
    public String toString() {
        return "Gerente " + nome + "\nSalario: " + salario + "\nNivel: " + nivel + "\n";
    }

    public String getNivel() {
        return nivel;
    }

    @Override
    public void reajuste(double valor) {
        salario = salario + salario * valor / 100;
    }
}
