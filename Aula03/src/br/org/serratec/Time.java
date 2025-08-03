package br.org.serratec;

public class Time {
    private String nome;
    private String tecnico;
    private Atleta[] atletas;

    public Time(String nome, String tecnico, Atleta[] atletas) {
        this.nome = nome;
        this.tecnico = tecnico;
        this.atletas = atletas;
    }

    @Override
    public String toString() {
        return "nome do time " + nome + "\ntecnico: " + tecnico;
    }

    public String getNome() {
        return nome;
    }

    public String getTecnico() {
        return tecnico;
    }

    public void adicionaAtleta(Atleta atleta) {
        for (int i = 0; i < atletas.length; i++) {
            if (atletas[i] == null){
                atletas[i] = atleta;
                break;
            }

            public void exibiratletas(){
                for(Atleta ateleta : atletas){
                   System.out.println(ateleta);
            }
        }
    }

}
