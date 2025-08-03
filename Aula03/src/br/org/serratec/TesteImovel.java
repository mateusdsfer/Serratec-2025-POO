package br.org.serratec;

public class TesteImovel {
    public static void main(String[] args) {
        Proprietario p1 = new Proprietario("mateus");
        Proprietario p2 = new Proprietario("chop");

        Imovel imovel1 = new Imovel("casa",20000.,p1);
        System.out.println(imovel1);
    }
}
