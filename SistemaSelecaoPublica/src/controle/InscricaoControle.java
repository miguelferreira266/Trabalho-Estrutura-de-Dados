package controle;

import dao.DisciplinaDAO;
import dao.InscricaoDAO;
import dao.ProfessorDAO;
import model.Inscricao;
import model.Professor;

import javax.swing.*;
import java.awt.event.*;
import java.util.List;

public class InscricaoControle implements ActionListener {

    private JTextField  tfCpf, tfDisc, tfProc;
    private JTextArea   taSaida;
    private InscricaoDAO  iDao = new InscricaoDAO();
    private ProfessorDAO  pDao = new ProfessorDAO();
    private DisciplinaDAO dDao = new DisciplinaDAO();

    public InscricaoControle(JTextField tfCpf, JTextField tfDisc,
                              JTextField tfProc, JTextArea taSaida) {
        this.tfCpf = tfCpf; this.tfDisc = tfDisc;
        this.tfProc = tfProc; this.taSaida = taSaida;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String cmd = e.getActionCommand();
        if      (cmd.equals("Inscrever")) inscrever();
        else if (cmd.equals("Remover"))   remover();
        else if (cmd.equals("Listar"))    listar();
        else if (cmd.equals("Limpar"))    limpar();
    }

    private void inscrever() {
        try {
            String cpf = tfCpf.getText().trim(), disc = tfDisc.getText().trim(), proc = tfProc.getText().trim();
            if (cpf.isEmpty())  { erro("Informe o CPF do Professor."); return; }
            if (disc.isEmpty()) { erro("Informe o Código da Disciplina."); return; }
            if (proc.isEmpty()) { erro("Informe o Código do Processo."); return; }
            Professor p = pDao.buscarPorCpf(cpf);
            if (p == null) { erro("Professor não encontrado!\nO professor precisa estar cadastrado antes de se inscrever."); return; }
            if (dDao.buscarPorCodigo(disc) == null) { erro("Disciplina não encontrada!\nCadastre a disciplina antes."); return; }
            if (iDao.existe(cpf, disc, proc)) { erro("Este professor já está inscrito nesta disciplina/processo!"); return; }
            iDao.cadastrar(new Inscricao(cpf, disc, proc));
            sucesso("Inscrição realizada com sucesso!");
            taSaida.setText("✔ Inscrição realizada:\nProfessor: " + p.nome
                    + "\nDisciplina: " + disc + "\nProcesso: " + proc);
            limpar();
        } catch (Exception ex) { erro("Erro ao inscrever: " + ex.getMessage()); }
    }

    private void remover() {
        String cpf = tfCpf.getText().trim(), disc = tfDisc.getText().trim(), proc = tfProc.getText().trim();
        if (cpf.isEmpty() || disc.isEmpty() || proc.isEmpty()) {
            erro("Preencha CPF, Disciplina e Processo para remover."); return;
        }
        int conf = JOptionPane.showConfirmDialog(null, "Confirmar remoção da inscrição?",
                "Confirmar Remoção", JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE);
        if (conf == JOptionPane.YES_OPTION) {
            boolean ok = iDao.remover(cpf, disc, proc);
            if (ok) { sucesso("Inscrição removida!"); taSaida.setText("✔ Inscrição removida!"); limpar(); }
            else      erro("Inscrição não encontrada!");
        }
    }

    private void listar() {
        List<Inscricao> lista = iDao.listarTodas();
        if (lista.isEmpty()) { taSaida.setText("Nenhuma inscrição encontrada."); return; }
        StringBuffer sb = new StringBuffer("=== Inscrições ===\n");
        for (Inscricao ins : lista) {
            Professor p = pDao.buscarPorCpf(ins.cpfProfessor);
            String nome = (p != null) ? p.nome : "Não encontrado";
            sb.append("CPF: " + ins.cpfProfessor + " | Professor: " + nome
                    + " | Disciplina: " + ins.codigoDisciplina
                    + " | Processo: " + ins.codigoProcesso + "\n");
        }
        taSaida.setText(sb.toString());
    }

    private void limpar() { tfCpf.setText(""); tfDisc.setText(""); tfProc.setText(""); }
    private void erro(String msg)    { JOptionPane.showMessageDialog(null, msg, "Erro", JOptionPane.ERROR_MESSAGE); }
    private void sucesso(String msg) { JOptionPane.showMessageDialog(null, msg, "Sucesso", JOptionPane.INFORMATION_MESSAGE); }
}
