package br.org.serratec;

public class Medico {
    protected String nome;
    protected String crm;
    protected double salario;

    public Medico() {
        this.nome = nome;
        this.crm = crm;
        this.salario = salario;
    }

    @Override
    public String toString() {
        return "crm" + crm + "nome" + nome + "salario" + salario;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getCrm() {
        return crm;
    }

    public void setCrm(String crm) {
        this.crm = crm;
    }

    public double getSalario() {
        return salario;
    }

    public void setSalario(double salario) {
        this.salario = salario;
    }
}
