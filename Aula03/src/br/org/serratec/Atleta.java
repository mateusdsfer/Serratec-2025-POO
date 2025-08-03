package br.org.serratec;

public class Atleta {
    private String nome;
    private int idade;


    public Atleta(String nome, int idade) {
        this.nome = nome;
        this.idade = idade;
    }

    public String getNome() {
        return nome;
    }

    public int getIdade() {
        return idade;
    }

    @Override
    public String toString() {
        return "Atleta{" + "nome=" + nome + ", idade=" + idade + '}';
    }
}
