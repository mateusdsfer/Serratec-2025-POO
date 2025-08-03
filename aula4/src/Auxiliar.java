public class Auxiliar {
    public abstract class Auxilia extends Funcionario {
        protected String categoria;

        public Auxilia(String nome, double salario, String cpf, double adicional, String categoria) {
            super(nome,salario,cpf);
            this.categoria = categoria;
        }

        @Override
        public String toString() {
            return "AssitenteADM: " + super.toString() + "\nCategoria: " + categoria;

        }

        public String getCategoria() {
            return categoria;
        }

        @Override
        public void reajuste(double valor) {
            salario = salario + salario * valor / 100;
        }
    }

}
