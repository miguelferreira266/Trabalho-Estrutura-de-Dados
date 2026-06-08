package model;

public class Disciplina {
    public String codigoDisciplina;
    public String nomeDisciplina;
    public String diaSemana;
    public String horarioInicio;
    public String horasDiarias;
    public String codigoCurso;

    public Disciplina() {}

    public Disciplina(String codigoDisciplina, String nomeDisciplina,
                      String diaSemana, String horarioInicio,
                      String horasDiarias, String codigoCurso) {
        this.codigoDisciplina = codigoDisciplina;
        this.nomeDisciplina   = nomeDisciplina;
        this.diaSemana        = diaSemana;
        this.horarioInicio    = horarioInicio;
        this.horasDiarias     = horasDiarias;
        this.codigoCurso      = codigoCurso;
    }

    @Override
    public String toString() {
        return codigoDisciplina + ";" + nomeDisciplina + ";" + diaSemana + ";"
             + horarioInicio + ";" + horasDiarias + ";" + codigoCurso;
    }
}
