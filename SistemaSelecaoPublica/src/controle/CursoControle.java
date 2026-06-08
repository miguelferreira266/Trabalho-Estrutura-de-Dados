package controle;

import dao.CursoDAO;
import dao.DisciplinaDAO;
import dao.InscricaoDAO;
import estruturas.Fila;
import model.Curso;
import model.Disciplina;

import javax.swing.*;
import java.awt.event.*;
import java.util.List;

public class CursoControle implements ActionListener {

    private JTextField tfCodigo, tfNome, tfArea;
    private JTextArea  taSaida;
    private CursoDAO      cDao = new CursoDAO();
    private DisciplinaDAO dDao = new DisciplinaDAO();
    private InscricaoDAO  iDao = new InscricaoDAO();

    public CursoControle(JTextField tfCodigo, JTextField tfNome,
                         JTextField tfArea, JTextArea taSaida) {
        this.tfCodigo = tfCodigo;
        this.tfNome   = tfNome;
        this.tfArea   = tfArea;
        this.taSaida  = taSaida;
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
            Curso c = new Curso(tfCodigo.getText().trim(),
                                tfNome.getText().trim(),
                                tfArea.getText().trim());
            if (c.codigoCurso.isEmpty() || c.nomeCurso.isEmpty()) {
                erro("Preencha o Código e o Nome do curso."); return;
            }
            cDao.cadastrar(c);
            sucesso("Curso cadastrado com sucesso!");
            taSaida.setText("✔ Curso cadastrado:\nCódigo: " + c.codigoCurso
                    + "\nNome: " + c.nomeCurso + "\nÁrea: " + c.areaConhecimento);
            limpar();
        } catch (Exception ex) { erro("Erro ao cadastrar: " + ex.getMessage()); }
    }

    private void buscar() {
        String cod = tfCodigo.getText().trim();
        if (cod.isEmpty()) { erro("Informe o Código para buscar."); return; }
        Curso c = cDao.buscarPorCodigo(cod);
        if (c != null)
            taSaida.setText("✔ Curso encontrado:\nCódigo: " + c.codigoCurso
                    + "\nNome: " + c.nomeCurso + "\nÁrea: " + c.areaConhecimento);
        else { erro("Curso não encontrado!"); taSaida.setText(""); }
    }

    private void atualizar() {
        try {
            Curso c = new Curso(tfCodigo.getText().trim(),
                                tfNome.getText().trim(),
                                tfArea.getText().trim());
            if (c.codigoCurso.isEmpty()) { erro("Informe o Código para atualizar."); return; }
            if (c.nomeCurso.isEmpty())   { erro("Informe o Nome para atualizar."); return; }
            boolean ok = cDao.atualizar(c);
            if (ok) { sucesso("Curso atualizado com sucesso!"); taSaida.setText("✔ Curso atualizado!"); limpar(); }
            else      erro("Curso não encontrado!");
        } catch (Exception ex) { erro("Erro ao atualizar: " + ex.getMessage()); }
    }

    private void remover() {
        String cod = tfCodigo.getText().trim();
        if (cod.isEmpty()) { erro("Informe o Código para remover."); return; }
        List<Disciplina> disciplinas = dDao.listarPorCurso(cod);
        String aviso = disciplinas.isEmpty()
                ? "Confirmar remoção do curso " + cod + "?"
                : "Este curso possui " + disciplinas.size() + " disciplina(s) vinculada(s)!\n"
                + "Ao remover, as disciplinas e suas inscrições também serão removidas!\nConfirmar?";
        int conf = JOptionPane.showConfirmDialog(null, aviso, "Confirmar Remoção", JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE);
        if (conf == JOptionPane.YES_OPTION) {
            for (Disciplina d : disciplinas) iDao.removerPorDisciplina(d.codigoDisciplina);
            dDao.removerPorCurso(cod);
            boolean ok = cDao.remover(cod);
            if (ok) { sucesso("Curso removido com sucesso!"); taSaida.setText("✔ Curso, disciplinas e inscrições removidos!"); limpar(); }
            else      erro("Curso não encontrado!");
        }
    }

    private void listar() {
        Fila fila = cDao.carregarFila();
        if (fila.estaVazia()) { taSaida.setText("Nenhum curso cadastrado."); return; }
        StringBuffer sb = new StringBuffer("=== Cursos Cadastrados ===\n");
        while (!fila.estaVazia()) {
            Curso c = (Curso) fila.desenfileirar();
            sb.append("Código: " + c.codigoCurso + " | Nome: " + c.nomeCurso + " | Área: " + c.areaConhecimento + "\n");
        }
        taSaida.setText(sb.toString());
    }

    private void limpar() { tfCodigo.setText(""); tfNome.setText(""); tfArea.setText(""); }

    private void erro(String msg) {
        JOptionPane.showMessageDialog(null, msg, "Erro", JOptionPane.ERROR_MESSAGE);
    }
    private void sucesso(String msg) {
        JOptionPane.showMessageDialog(null, msg, "Sucesso", JOptionPane.INFORMATION_MESSAGE);
    }
}
