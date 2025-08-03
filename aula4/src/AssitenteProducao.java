public class AssitenteProducao extends Assistente {
    private int meta;

    public AssitenteProducao(String nome, double salario, String cpf, double adicional, int meta) {
        super(nome, salario, cpf, adicional);
        this.meta = meta;
    }

    @Override
    public String toString() {
        return "AssitenteProducao: " + super.toString() + ", meta: " + meta;
    }

    public int getMeta() {
        return meta;
    }
}
