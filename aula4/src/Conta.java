public interface Conta {
    public static final double TAXAS = 10.;

    public boolean saque(double valor);
    public void deposito(double valor);
}
