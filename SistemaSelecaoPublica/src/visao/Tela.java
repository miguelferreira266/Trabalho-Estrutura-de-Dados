package visao;

import controle.*;

import javax.swing.*;
import java.awt.*;

public class Tela extends JFrame {

    private static final long serialVersionUID = 1L;

    public Tela() {
        setTitle("Sistema de Seleção Pública");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(700, 580);
        setLocationRelativeTo(null);
        setResizable(false);

        getContentPane().setLayout(null);

        JTabbedPane tabbedPane = new JTabbedPane();
        tabbedPane.setBounds(0, 0, 690, 550);
        getContentPane().add(tabbedPane);

        tabbedPane.addTab("Cursos",            null, abaCurso(),           "Cadastro de Cursos");
        tabbedPane.addTab("Disciplinas",       null, abaDisciplina(),      "Cadastro de Disciplinas");
        tabbedPane.addTab("Professores",       null, abaProfessor(),       "Cadastro de Professores");
        tabbedPane.addTab("Inscrições",        null, abaInscricao(),       "Gerenciar Inscrições");
        tabbedPane.addTab("Inscritos",         null, abaInscritos(),       "Inscritos por Disciplina");
        tabbedPane.addTab("Processos Abertos", null, abaProcessosAbertos(),"Disciplinas com Processos Abertos");
    }

    
    private JPanel abaCurso() {
        JPanel tab = new JPanel();
        tab.setLayout(null);

        
        JLabel lblCod  = lbl("Código:");             lblCod .setBounds(20, 20, 120, 25); tab.add(lblCod);
        JLabel lblNome = lbl("Nome:");                lblNome.setBounds(20, 55, 120, 25); tab.add(lblNome);
        JLabel lblArea = lbl("Área Conhecimento:");   lblArea.setBounds(20, 90, 150, 25); tab.add(lblArea);

        
        JTextField tfCod  = tf(); tfCod .setBounds(175, 20, 180, 25); tab.add(tfCod);
        JTextField tfNome = tf(); tfNome.setBounds(175, 55, 350, 25); tab.add(tfNome);
        JTextField tfArea = tf(); tfArea.setBounds(175, 90, 350, 25); tab.add(tfArea);

        
        JButton btnCadastrar = btn("Cadastrar"); btnCadastrar.setBounds(20,  130, 130, 30); tab.add(btnCadastrar);
        JButton btnBuscar    = btn("Buscar");    btnBuscar   .setBounds(160, 130, 130, 30); tab.add(btnBuscar);
        JButton btnAtualizar = btn("Atualizar"); btnAtualizar.setBounds(300, 130, 130, 30); tab.add(btnAtualizar);
        JButton btnRemover   = btn("Remover");   btnRemover  .setBounds(440, 130, 130, 30); tab.add(btnRemover);
        JButton btnListar    = btn("Listar");    btnListar   .setBounds(20,  170, 130, 30); tab.add(btnListar);
        JButton btnLimpar    = btn("Limpar");    btnLimpar   .setBounds(160, 170, 130, 30); tab.add(btnLimpar);

        
        JTextArea ta = new JTextArea();
        ta.setFont(new Font("Monospaced", Font.PLAIN, 13));
        ta.setEditable(false);
        JScrollPane sc = new JScrollPane(ta);
        sc.setBounds(20, 210, 645, 290);
        tab.add(sc);

        
        CursoControle ctrl = new CursoControle(tfCod, tfNome, tfArea, ta);
        btnCadastrar.addActionListener(ctrl); btnBuscar.addActionListener(ctrl);
        btnAtualizar.addActionListener(ctrl); btnRemover.addActionListener(ctrl);
        btnListar   .addActionListener(ctrl); btnLimpar .addActionListener(ctrl);

        return tab;
    }

    
    private JPanel abaDisciplina() {
        JPanel tab = new JPanel();
        tab.setLayout(null);

        JLabel l1 = lbl("Código:");          l1.setBounds(20, 15, 140, 25); tab.add(l1);
        JLabel l2 = lbl("Nome:");            l2.setBounds(20, 48, 140, 25); tab.add(l2);
        JLabel l3 = lbl("Dia da Semana:");   l3.setBounds(20, 81, 140, 25); tab.add(l3);
        JLabel l4 = lbl("Horário Início:");  l4.setBounds(20,114, 140, 25); tab.add(l4);
        JLabel l5 = lbl("Horas Diárias:");   l5.setBounds(20,147, 140, 25); tab.add(l5);
        JLabel l6 = lbl("Cód. Curso:");      l6.setBounds(20,180, 140, 25); tab.add(l6);

        JTextField tfCod      = tf(); tfCod     .setBounds(165, 15, 180, 25); tab.add(tfCod);
        JTextField tfNome     = tf(); tfNome    .setBounds(165, 48, 350, 25); tab.add(tfNome);
        JTextField tfDia      = tf(); tfDia     .setBounds(165, 81, 180, 25); tab.add(tfDia);
        JTextField tfHorario  = tf(); tfHorario .setBounds(165,114, 180, 25); tab.add(tfHorario);
        JTextField tfHoras    = tf(); tfHoras   .setBounds(165,147,  80, 25); tab.add(tfHoras);
        JTextField tfCurso    = tf(); tfCurso   .setBounds(165,180, 180, 25); tab.add(tfCurso);

        JButton btnCadastrar = btn("Cadastrar"); btnCadastrar.setBounds(20,  215, 130, 30); tab.add(btnCadastrar);
        JButton btnBuscar    = btn("Buscar");    btnBuscar   .setBounds(160, 215, 130, 30); tab.add(btnBuscar);
        JButton btnAtualizar = btn("Atualizar"); btnAtualizar.setBounds(300, 215, 130, 30); tab.add(btnAtualizar);
        JButton btnRemover   = btn("Remover");   btnRemover  .setBounds(440, 215, 130, 30); tab.add(btnRemover);
        JButton btnListar    = btn("Listar");    btnListar   .setBounds(20,  252, 130, 30); tab.add(btnListar);
        JButton btnLimpar    = btn("Limpar");    btnLimpar   .setBounds(160, 252, 130, 30); tab.add(btnLimpar);

        JTextArea ta = new JTextArea();
        ta.setFont(new Font("Monospaced", Font.PLAIN, 13));
        ta.setEditable(false);
        JScrollPane sc = new JScrollPane(ta);
        sc.setBounds(20, 292, 645, 210);
        tab.add(sc);

        DisciplinaControle ctrl = new DisciplinaControle(
                tfCod, tfNome, tfDia, tfHorario, tfHoras, tfCurso, ta);
        btnCadastrar.addActionListener(ctrl); btnBuscar.addActionListener(ctrl);
        btnAtualizar.addActionListener(ctrl); btnRemover.addActionListener(ctrl);
        btnListar   .addActionListener(ctrl); btnLimpar .addActionListener(ctrl);

        return tab;
    }

    
    private JPanel abaProfessor() {
        JPanel tab = new JPanel();
        tab.setLayout(null);

        JLabel l1 = lbl("CPF:");               l1.setBounds(20, 20, 160, 25); tab.add(l1);
        JLabel l2 = lbl("Nome:");              l2.setBounds(20, 55, 160, 25); tab.add(l2);
        JLabel l3 = lbl("Área de Inscrição:"); l3.setBounds(20, 90, 160, 25); tab.add(l3);
        JLabel l4 = lbl("Pontos (validados):"); l4.setBounds(20,125, 160, 25); tab.add(l4);

        JTextField tfCpf    = tf(); tfCpf   .setBounds(185, 20, 220, 25); tab.add(tfCpf);
        JTextField tfNome   = tf(); tfNome  .setBounds(185, 55, 350, 25); tab.add(tfNome);
        JTextField tfArea   = tf(); tfArea  .setBounds(185, 90, 300, 25); tab.add(tfArea);
        JTextField tfPontos = tf(); tfPontos.setBounds(185,125,  80, 25); tab.add(tfPontos);

        JButton btnCadastrar = btn("Cadastrar"); btnCadastrar.setBounds(20,  165, 130, 30); tab.add(btnCadastrar);
        JButton btnBuscar    = btn("Buscar");    btnBuscar   .setBounds(160, 165, 130, 30); tab.add(btnBuscar);
        JButton btnAtualizar = btn("Atualizar"); btnAtualizar.setBounds(300, 165, 130, 30); tab.add(btnAtualizar);
        JButton btnRemover   = btn("Remover");   btnRemover  .setBounds(440, 165, 130, 30); tab.add(btnRemover);
        JButton btnListar    = btn("Listar");    btnListar   .setBounds(20,  205, 130, 30); tab.add(btnListar);
        JButton btnLimpar    = btn("Limpar");    btnLimpar   .setBounds(160, 205, 130, 30); tab.add(btnLimpar);

        JTextArea ta = new JTextArea();
        ta.setFont(new Font("Monospaced", Font.PLAIN, 13));
        ta.setEditable(false);
        JScrollPane sc = new JScrollPane(ta);
        sc.setBounds(20, 245, 645, 260);
        tab.add(sc);

        ProfessorControle ctrl = new ProfessorControle(tfCpf, tfNome, tfArea, tfPontos, ta);
        btnCadastrar.addActionListener(ctrl); btnBuscar.addActionListener(ctrl);
        btnAtualizar.addActionListener(ctrl); btnRemover.addActionListener(ctrl);
        btnListar   .addActionListener(ctrl); btnLimpar .addActionListener(ctrl);

        return tab;
    }

    
    private JPanel abaInscricao() {
        JPanel tab = new JPanel();
        tab.setLayout(null);

        JLabel l1 = lbl("CPF do Professor:"); l1.setBounds(20, 20, 160, 25); tab.add(l1);
        JLabel l2 = lbl("Cód. Disciplina:");  l2.setBounds(20, 55, 160, 25); tab.add(l2);
        JLabel l3 = lbl("Cód. Processo:");    l3.setBounds(20, 90, 160, 25); tab.add(l3);

        JTextField tfCpf  = tf(); tfCpf .setBounds(185, 20, 220, 25); tab.add(tfCpf);
        JTextField tfDisc = tf(); tfDisc.setBounds(185, 55, 220, 25); tab.add(tfDisc);
        JTextField tfProc = tf(); tfProc.setBounds(185, 90, 220, 25); tab.add(tfProc);

        JButton btnInscrever = btn("Inscrever"); btnInscrever.setBounds(20,  130, 130, 30); tab.add(btnInscrever);
        JButton btnRemover   = btn("Remover");   btnRemover  .setBounds(160, 130, 130, 30); tab.add(btnRemover);
        JButton btnListar    = btn("Listar");    btnListar   .setBounds(300, 130, 130, 30); tab.add(btnListar);
        JButton btnLimpar    = btn("Limpar");    btnLimpar   .setBounds(440, 130, 130, 30); tab.add(btnLimpar);

        JTextArea ta = new JTextArea();
        ta.setFont(new Font("Monospaced", Font.PLAIN, 13));
        ta.setEditable(false);
        JScrollPane sc = new JScrollPane(ta);
        sc.setBounds(20, 175, 645, 330);
        tab.add(sc);

        InscricaoControle ctrl = new InscricaoControle(tfCpf, tfDisc, tfProc, ta);
        btnInscrever.addActionListener(ctrl); btnRemover.addActionListener(ctrl);
        btnListar   .addActionListener(ctrl); btnLimpar .addActionListener(ctrl);

        return tab;
    }

    
    private JPanel abaInscritos() {
        JPanel tab = new JPanel();
        tab.setLayout(null);

        JLabel l1 = lbl("Cód. Disciplina:"); l1.setBounds(20, 20, 160, 25); tab.add(l1);
        JTextField tfCod = tf(); tfCod.setBounds(185, 20, 200, 25); tab.add(tfCod);

        JButton btnConsultar = btn("Consultar"); btnConsultar.setBounds(20, 58, 130, 30); tab.add(btnConsultar);
        JButton btnLimpar    = btn("Limpar");    btnLimpar   .setBounds(160, 58, 130, 30); tab.add(btnLimpar);

        JTextArea ta = new JTextArea();
        ta.setFont(new Font("Monospaced", Font.PLAIN, 13));
        ta.setEditable(false);
        JScrollPane sc = new JScrollPane(ta);
        sc.setBounds(20, 100, 645, 405);
        tab.add(sc);

        InscritosControle ctrl = new InscritosControle(tfCod, ta);
        btnConsultar.addActionListener(ctrl);
        btnLimpar   .addActionListener(ctrl);

        return tab;
    }

    
    private JPanel abaProcessosAbertos() {
        JPanel tab = new JPanel();
        tab.setLayout(null);

        JLabel lblInfo = new JLabel("Disciplinas agrupadas por processo (via Tabela de Espalhamento):");
        lblInfo.setFont(new Font("SansSerif", Font.BOLD, 13));
        lblInfo.setBounds(20, 15, 600, 25);
        tab.add(lblInfo);

        JButton btnCarregar = btn("Carregar"); btnCarregar.setBounds(20, 48, 130, 30); tab.add(btnCarregar);
        JButton btnLimpar   = btn("Limpar");   btnLimpar  .setBounds(160, 48, 130, 30); tab.add(btnLimpar);

        JTextArea ta = new JTextArea();
        ta.setFont(new Font("Monospaced", Font.PLAIN, 13));
        ta.setEditable(false);
        JScrollPane sc = new JScrollPane(ta);
        sc.setBounds(20, 90, 645, 415);
        tab.add(sc);

        ProcessosAbertosControle ctrl = new ProcessosAbertosControle(ta);
        btnCarregar.addActionListener(ctrl);
        btnLimpar  .addActionListener(ctrl);

        return tab;
    }

    
    private JLabel lbl(String texto) {
        JLabel l = new JLabel(texto);
        l.setFont(new Font("SansSerif", Font.PLAIN, 14));
        return l;
    }

    private JTextField tf() {
        JTextField tf = new JTextField();
        tf.setFont(new Font("SansSerif", Font.PLAIN, 14));
        return tf;
    }

    private JButton btn(String texto) {
        JButton b = new JButton(texto);
        b.setFont(new Font("SansSerif", Font.PLAIN, 14));
        return b;
    }

 
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Tela().setVisible(true));
    }
}
