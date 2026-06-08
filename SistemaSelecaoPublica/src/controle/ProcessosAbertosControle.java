package controle;

import dao.DisciplinaDAO;
import dao.InscricaoDAO;
import estruturas.TabelaEspalhamento;
import model.Disciplina;
import model.Inscricao;

import java.awt.event.*;
import java.util.ArrayList;
import java.util.List;
import javax.swing.*;

public class ProcessosAbertosControle implements ActionListener {

    private JTextArea     taSaida;
    private InscricaoDAO  iDao = new InscricaoDAO();
    private DisciplinaDAO dDao = new DisciplinaDAO();

    public ProcessosAbertosControle(JTextArea taSaida) {
        this.taSaida = taSaida;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getActionCommand().equals("Carregar")) carregar();
        else if (e.getActionCommand().equals("Limpar")) taSaida.setText("");
    }

    @SuppressWarnings("unchecked")
    private void carregar() {
        
        TabelaEspalhamento tabela   = new TabelaEspalhamento();
        List<Inscricao>    inscricoes = iDao.listarTodas();

        for (Inscricao ins : inscricoes) {
            String     chave = ins.codigoProcesso;
            Disciplina d     = dDao.buscarPorCodigo(ins.codigoDisciplina);
            if (d == null) continue;

            List<Disciplina> lista = (List<Disciplina>) tabela.buscar(chave);
            if (lista == null) {
                lista = new ArrayList<>();
                tabela.inserir(chave, lista);
            }
            
            boolean existe = false;
            for (Disciplina x : lista)
                if (x.codigoDisciplina.equals(d.codigoDisciplina)) { existe = true; break; }
            if (!existe) lista.add(d);
        }

        if (tabela.tamanho() == 0) {
            taSaida.setText("Nenhum processo aberto encontrado."); return;
        }

        StringBuffer sb = new StringBuffer(
                "=== Disciplinas com Processos Abertos (Tabela de Espalhamento) ===\n\n");
        for (String proc : tabela.listarChaves()) {
            sb.append("Processo: " + proc + "\n");
            sb.append("-".repeat(60) + "\n");
            List<Disciplina> lista = (List<Disciplina>) tabela.buscar(proc);
            for (Disciplina d : lista)
                sb.append("  Cód: " + d.codigoDisciplina + " | " + d.nomeDisciplina
                        + " | " + d.diaSemana + " " + d.horarioInicio
                        + " | Curso: " + d.codigoCurso + "\n");
            sb.append("\n");
        }
        taSaida.setText(sb.toString());
    }
}
