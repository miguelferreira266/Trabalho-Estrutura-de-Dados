package model;

public class Inscricao {
    public String cpfProfessor;
    public String codigoDisciplina;
    public String codigoProcesso;

    public Inscricao() {}

    public Inscricao(String cpfProfessor, String codigoDisciplina, String codigoProcesso) {
        this.cpfProfessor     = cpfProfessor;
        this.codigoDisciplina = codigoDisciplina;
        this.codigoProcesso   = codigoProcesso;
    }

    @Override
    public String toString() {
        return cpfProfessor + ";" + codigoDisciplina + ";" + codigoProcesso;
    }
}
