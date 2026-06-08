package model;

public class Curso {
    public String codigoCurso;
    public String nomeCurso;
    public String areaConhecimento;

    public Curso() {}

    public Curso(String codigoCurso, String nomeCurso, String areaConhecimento) {
        this.codigoCurso      = codigoCurso;
        this.nomeCurso        = nomeCurso;
        this.areaConhecimento = areaConhecimento;
    }

    @Override
    public String toString() {
        return codigoCurso + ";" + nomeCurso + ";" + areaConhecimento;
    }
}
