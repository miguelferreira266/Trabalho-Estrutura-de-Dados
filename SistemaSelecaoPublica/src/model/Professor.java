package model;

public class Professor {
    public String cpf;
    public String nome;
    public String areaInscricao;
    public int    pontos;

    public Professor() {}

    public Professor(String cpf, String nome, String areaInscricao, int pontos) {
        this.cpf           = cpf;
        this.nome          = nome;
        this.areaInscricao = areaInscricao;
        this.pontos        = pontos;
    }

    @Override
    public String toString() {
        return cpf + ";" + nome + ";" + areaInscricao + ";" + pontos;
    }
}
