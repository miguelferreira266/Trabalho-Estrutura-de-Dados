package controle;

import dao.InscricaoDAO;
import dao.ProfessorDAO;
import estruturas.Ordenacao;
import model.Inscricao;
import model.Professor;

import java.awt.event.*;
import java.util.ArrayList;
import java.util.List;
import javax.swing.*;

public class InscritosControle implements ActionListener {

    private JTextField   tfCodigo;
    private JTextArea    taSaida;
    private InscricaoDAO iDao = new InscricaoDAO();
    private ProfessorDAO pDao = new ProfessorDAO();

    public InscritosControle(JTextField tfCodigo, JTextArea taSaida) {
        this.tfCodigo = tfCodigo;
        this.taSaida  = taSaida;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getActionCommand().equals("Consultar")) consultar();
        else if (e.getActionCommand().equals("Limpar")) { tfCodigo.setText(""); taSaida.setText(""); }
    }

    private void consultar() {
        String cod = tfCodigo.getText().trim();
        if (cod.isEmpty()) { taSaida.setText("Informe o Código da Disciplina."); return; }

        List<Inscricao> inscricoes = iDao.listarPorDisciplina(cod);
        if (inscricoes.isEmpty()) { taSaida.setText("Nenhum inscrito encontrado para esta disciplina."); return; }

        
        List<Professor> professores = new ArrayList<>();
        for (Inscricao ins : inscricoes) {
            Professor p = pDao.buscarPorCpf(ins.cpfProfessor);
            if (p != null) professores.add(p);
        }

        
        Ordenacao.bubbleSortProfessores(professores);

        StringBuffer sb = new StringBuffer(
                "=== Inscritos na Disciplina: " + cod + " (Ordenado por Pontos) ===\n");
        sb.append(String.format("%-15s %-30s %-25s %-8s\n", "CPF", "Nome", "Área", "Pontos"));
        sb.append("-".repeat(80) + "\n");
        for (Professor p : professores)
            sb.append(String.format("%-15s %-30s %-25s %-8d\n",
                    p.cpf, p.nome, p.areaInscricao, p.pontos));

        taSaida.setText(sb.toString());
    }
}
