package controle;

import dao.InscricaoDAO;
import dao.ProfessorDAO;
import estruturas.Fila;
import model.Professor;

import javax.swing.*;
import java.awt.event.*;

public class ProfessorControle implements ActionListener {

    private JTextField tfCpf, tfNome, tfArea, tfPontos;
    private JTextArea  taSaida;
    private ProfessorDAO dao  = new ProfessorDAO();
    private InscricaoDAO iDao = new InscricaoDAO();

    public ProfessorControle(JTextField tfCpf, JTextField tfNome,
                              JTextField tfArea, JTextField tfPontos,
                              JTextArea taSaida) {
        this.tfCpf = tfCpf; this.tfNome = tfNome;
        this.tfArea = tfArea; this.tfPontos = tfPontos;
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
            Professor p = fromForm(); if (p == null) return;
            dao.cadastrar(p);
            sucesso("Professor cadastrado com sucesso!");
            taSaida.setText("✔ Professor cadastrado:\nCPF: " + p.cpf
                    + "\nNome: " + p.nome + "\nÁrea: " + p.areaInscricao + "\nPontos: " + p.pontos);
            limpar();
        } catch (Exception ex) { erro("Erro ao cadastrar: " + ex.getMessage()); }
    }

    private void buscar() {
        String cpf = tfCpf.getText().trim();
        if (cpf.isEmpty()) { erro("Informe o CPF para buscar."); return; }
        Professor p = dao.buscarPorCpf(cpf);
        if (p != null)
            taSaida.setText("✔ Professor encontrado:\nCPF: " + p.cpf
                    + "\nNome: " + p.nome + "\nÁrea: " + p.areaInscricao + "\nPontos: " + p.pontos);
        else { erro("Professor não encontrado!"); taSaida.setText(""); }
    }

    private void atualizar() {
        try {
            Professor p = fromForm(); if (p == null) return;
            boolean ok = dao.atualizar(p);
            if (ok) { sucesso("Professor atualizado com sucesso!"); taSaida.setText("✔ Professor atualizado!"); limpar(); }
            else      erro("Professor não encontrado!");
        } catch (Exception ex) { erro("Erro ao atualizar: " + ex.getMessage()); }
    }

    private void remover() {
        String cpf = tfCpf.getText().trim();
        if (cpf.isEmpty()) { erro("Informe o CPF para remover."); return; }
        int conf = JOptionPane.showConfirmDialog(null,
                "Ao remover o professor " + cpf + ", suas inscrições também serão removidas!\nConfirmar?",
                "Confirmar Remoção", JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE);
        if (conf == JOptionPane.YES_OPTION) {
            iDao.removerPorProfessor(cpf);
            boolean ok = dao.remover(cpf);
            if (ok) { sucesso("Professor e inscrições removidos!"); taSaida.setText("✔ Removido com sucesso!"); limpar(); }
            else      erro("Professor não encontrado!");
        }
    }

    private void listar() {
        Fila fila = dao.carregarFila();
        if (fila.estaVazia()) { taSaida.setText("Nenhum professor cadastrado."); return; }
        StringBuffer sb = new StringBuffer("=== Professores Cadastrados ===\n");
        while (!fila.estaVazia()) {
            Professor p = (Professor) fila.desenfileirar();
            sb.append("CPF: " + p.cpf + " | Nome: " + p.nome
                    + " | Área: " + p.areaInscricao + " | Pontos: " + p.pontos + "\n");
        }
        taSaida.setText(sb.toString());
    }

    private Professor fromForm() {
        String cpf = tfCpf.getText().trim(), nome = tfNome.getText().trim();
        String area = tfArea.getText().trim(), ptsStr = tfPontos.getText().trim();
        if (cpf.isEmpty())  { erro("Informe o CPF."); return null; }
        if (nome.isEmpty()) { erro("Informe o Nome."); return null; }
        int pontos;
        try {
            pontos = Integer.parseInt(ptsStr);
            if (pontos < 0) { erro("Pontos não pode ser negativo."); return null; }
        } catch (NumberFormatException ex) { erro("Pontos inválido! Informe um número inteiro."); return null; }
        return new Professor(cpf, nome, area, pontos);
    }

    private void limpar() { tfCpf.setText(""); tfNome.setText(""); tfArea.setText(""); tfPontos.setText(""); }
    private void erro(String msg)    { JOptionPane.showMessageDialog(null, msg, "Erro", JOptionPane.ERROR_MESSAGE); }
    private void sucesso(String msg) { JOptionPane.showMessageDialog(null, msg, "Sucesso", JOptionPane.INFORMATION_MESSAGE); }
}
