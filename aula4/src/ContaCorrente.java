public class ContaCorrente implements Conta{
    private double saldo;
    private String titular;

    public ContaCorrente(double saldo, String titular) {
        this.saldo = saldo;
        this.titular = titular;
    }


    @Override
    public String toString() {
        return "ContaCorrente{" +
                "saldo=" + saldo +
                ", titular='" + titular + '\'' +
                '}';
    }

    @Override
    public boolean saque(double valor) {
        if (valor <= saldo) {
            saldo -= valor;
            return true;
        }
    }

    @Override
    public void deposito(double valor) {
        if (0 < valor) {
            saldo += valor;
            System.out.println("Saldo atual: " + saldo);

        }else {
          System.out.println("Valor invalido:");
        }
        }
    }



}
