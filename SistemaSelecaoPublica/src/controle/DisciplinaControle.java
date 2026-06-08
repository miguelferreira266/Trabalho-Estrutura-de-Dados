package controle;

import dao.CursoDAO;
import dao.DisciplinaDAO;
import dao.InscricaoDAO;
import estruturas.Fila;
import model.Disciplina;

import javax.swing.*;
import java.awt.event.*;

public class DisciplinaControle implements ActionListener {

    private JTextField tfCodigo, tfNome, tfDia, tfHorario, tfHoras, tfCurso;
    private JTextArea  taSaida;
    private DisciplinaDAO dDao = new DisciplinaDAO();
    private InscricaoDAO  iDao = new InscricaoDAO();
    private CursoDAO      cDao = new CursoDAO();

    public DisciplinaControle(JTextField tfCodigo, JTextField tfNome,
                               JTextField tfDia,    JTextField tfHorario,
                               JTextField tfHoras,  JTextField tfCurso,
                               JTextArea  taSaida) {
        this.tfCodigo = tfCodigo; this.tfNome = tfNome;
        this.tfDia = tfDia; this.tfHorario = tfHorario;
        this.tfHoras = tfHoras; this.tfCurso = tfCurso;
        this.taSaida = taSaida;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String cmd = e.getActionCommand();
        if      (cmd.equals("Cadastrar")) cadastrar();
        else if (cmd.equals("Buscar"))    buscar();
        else if (cmd.equals("Atualizar")) atualizar();
        else if (cmd.equals("Remover"))   remover();
        else if (cmd.equals("Listar"))    listar();
        else if (cmd.equals("Limpar"))    limpar();
    }

    private void cadastrar() {
        try {
            Disciplina d = fromForm(); if (d == null) return;
            dDao.cadastrar(d);
            sucesso("Disciplina cadastrada com sucesso!");
            taSaida.setText("✔ Disciplina cadastrada:\nCódigo: " + d.codigoDisciplina
                    + "\nNome: " + d.nomeDisciplina + "\nCurso: " + d.codigoCurso);
            limpar();
        } catch (Exception ex) { erro("Erro ao cadastrar: " + ex.getMessage()); }
    }

    private void buscar() {
        String cod = tfCodigo.getText().trim();
        if (cod.isEmpty()) { erro("Informe o Código para buscar."); return; }
        Disciplina d = dDao.buscarPorCodigo(cod);
        if (d != null)
            taSaida.setText("✔ Disciplina encontrada:\nCódigo: " + d.codigoDisciplina
                    + "\nNome: " + d.nomeDisciplina + "\nDia: " + d.diaSemana
                    + "\nHorário: " + d.horarioInicio + "\nHoras: " + d.horasDiarias
                    + "\nCurso: " + d.codigoCurso);
        else { erro("Disciplina não encontrada!"); taSaida.setText(""); }
    }

    private void atualizar() {
        try {
            Disciplina d = fromForm(); if (d == null) return;
            boolean ok = dDao.atualizar(d);
            if (ok) { sucesso("Disciplina atualizada com sucesso!"); taSaida.setText("✔ Disciplina atualizada!"); limpar(); }
            else      erro("Disciplina não encontrada!");
        } catch (Exception ex) { erro("Erro ao atualizar: " + ex.getMessage()); }
    }

    private void remover() {
        String cod = tfCodigo.getText().trim();
        if (cod.isEmpty()) { erro("Informe o Código para remover."); return; }
        int conf = JOptionPane.showConfirmDialog(null,
                "Remover disciplina " + cod + " e todas as suas inscrições?",
                "Confirmar Remoção", JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE);
        if (conf == JOptionPane.YES_OPTION) {
            iDao.removerPorDisciplina(cod);
            boolean ok = dDao.remover(cod);
            if (ok) { sucesso("Disciplina e inscrições removidas!"); taSaida.setText("✔ Removido com sucesso!"); limpar(); }
            else      erro("Disciplina não encontrada!");
        }
    }

    private void listar() {
        Fila fila = dDao.carregarFila();
        if (fila.estaVazia()) { taSaida.setText("Nenhuma disciplina cadastrada."); return; }
        StringBuffer sb = new StringBuffer("=== Disciplinas Cadastradas ===\n");
        while (!fila.estaVazia()) {
            Disciplina d = (Disciplina) fila.desenfileirar();
            sb.append("Cód: " + d.codigoDisciplina + " | " + d.nomeDisciplina
                    + " | " + d.diaSemana + " " + d.horarioInicio
                    + " | " + d.horasDiarias + "h | Curso: " + d.codigoCurso + "\n");
        }
        taSaida.setText(sb.toString());
    }

    private Disciplina fromForm() {
        String cod = tfCodigo.getText().trim(), nome = tfNome.getText().trim();
        String dia = tfDia.getText().trim(), horario = tfHorario.getText().trim();
        String horas = tfHoras.getText().trim(), curso = tfCurso.getText().trim();
        if (cod.isEmpty() || nome.isEmpty()) { erro("Preencha ao menos o Código e o Nome."); return null; }
        try {
            int h = Integer.parseInt(horas);
            if (h <= 0) { erro("Horas Diárias deve ser maior que zero."); return null; }
        } catch (NumberFormatException ex) { erro("Horas Diárias inválido! Informe um número inteiro."); return null; }
        if (curso.isEmpty()) { erro("Informe o Código do Curso."); return null; }
        if (cDao.buscarPorCodigo(curso) == null) { erro("Curso não encontrado!\nCadastre o curso antes de adicionar a disciplina."); return null; }
        return new Disciplina(cod, nome, dia, horario, horas, curso);
    }

    private void limpar() {
        tfCodigo.setText(""); tfNome.setText(""); tfDia.setText("");
        tfHorario.setText(""); tfHoras.setText(""); tfCurso.setText("");
    }
    private void erro(String msg)    { JOptionPane.showMessageDialog(null, msg, "Erro", JOptionPane.ERROR_MESSAGE); }
    private void sucesso(String msg) { JOptionPane.showMessageDialog(null, msg, "Sucesso", JOptionPane.INFORMATION_MESSAGE); }
}
