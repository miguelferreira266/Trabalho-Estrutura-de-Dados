package dao;

import estruturas.ListaEncadeada;
import model.Inscricao;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class InscricaoDAO {

    private static final String ARQUIVO = "inscricoes.csv";

    public ListaEncadeada carregar() {
        ListaEncadeada lista = new ListaEncadeada();
        File arq = new File(ARQUIVO);
        if (!arq.exists()) return lista;
        try {
            BufferedReader br = new BufferedReader(new FileReader(arq));
            String linha = br.readLine();
            while (linha != null) {
                if (!linha.trim().isEmpty()) {
                    String[] v = linha.split(";");
                    lista.adicionarFim(new Inscricao(v[0].trim(), v[1].trim(), v[2].trim()));
                }
                linha = br.readLine();
            }
            br.close();
        } catch (Exception e) { e.printStackTrace(); }
        return lista;
    }

    public void salvar(ListaEncadeada lista) {
        try {
            PrintWriter pw = new PrintWriter(new FileWriter(new File(ARQUIVO), false));
            for (int i = 0; i < lista.tamanho(); i++)
                pw.print(lista.obter(i).toString() + "\r\n");
            pw.flush(); pw.close();
        } catch (Exception e) { e.printStackTrace(); }
    }

    public void cadastrar(Inscricao ins) throws Exception {
        File arq = new File(ARQUIVO);
        PrintWriter pw = new PrintWriter(new FileWriter(arq, arq.exists()));
        pw.print(ins.toString() + "\r\n");
        pw.flush(); pw.close();
    }

    public boolean existe(String cpf, String codDisc, String codProc) {
        ListaEncadeada lista = carregar();
        for (int i = 0; i < lista.tamanho(); i++) {
            try {
                Inscricao ins = (Inscricao) lista.obter(i);
                if (ins.cpfProfessor.equals(cpf)
                        && ins.codigoDisciplina.equals(codDisc)
                        && ins.codigoProcesso.equals(codProc)) return true;
            } catch (Exception e) { e.printStackTrace(); }
        }
        return false;
    }

    public void removerPorDisciplina(String codigoDisciplina) {
        ListaEncadeada lista = carregar();
        ListaEncadeada nova  = new ListaEncadeada();
        for (int i = 0; i < lista.tamanho(); i++) {
            try {
                Inscricao ins = (Inscricao) lista.obter(i);
                if (!ins.codigoDisciplina.equals(codigoDisciplina)) nova.adicionarFim(ins);
            } catch (Exception e) { e.printStackTrace(); }
        }
        salvar(nova);
    }

    public void removerPorProfessor(String cpf) {
        ListaEncadeada lista = carregar();
        ListaEncadeada nova  = new ListaEncadeada();
        for (int i = 0; i < lista.tamanho(); i++) {
            try {
                Inscricao ins = (Inscricao) lista.obter(i);
                if (!ins.cpfProfessor.equals(cpf)) nova.adicionarFim(ins);
            } catch (Exception e) { e.printStackTrace(); }
        }
        salvar(nova);
    }

    public boolean remover(String cpf, String codDisc, String codProc) {
        ListaEncadeada lista = carregar();
        for (int i = 0; i < lista.tamanho(); i++) {
            try {
                Inscricao ins = (Inscricao) lista.obter(i);
                if (ins.cpfProfessor.equals(cpf)
                        && ins.codigoDisciplina.equals(codDisc)
                        && ins.codigoProcesso.equals(codProc)) {
                    lista.remover(i);
                    salvar(lista);
                    return true;
                }
            } catch (Exception e) { e.printStackTrace(); }
        }
        return false;
    }

    public List<Inscricao> listarPorDisciplina(String codDisc) {
        List<Inscricao> resultado = new ArrayList<>();
        ListaEncadeada lista = carregar();
        for (int i = 0; i < lista.tamanho(); i++) {
            try {
                Inscricao ins = (Inscricao) lista.obter(i);
                if (ins.codigoDisciplina.equals(codDisc)) resultado.add(ins);
            } catch (Exception e) { e.printStackTrace(); }
        }
        return resultado;
    }

    public List<Inscricao> listarTodas() {
        List<Inscricao> resultado = new ArrayList<>();
        ListaEncadeada lista = carregar();
        for (int i = 0; i < lista.tamanho(); i++) {
            try { resultado.add((Inscricao) lista.obter(i)); }
            catch (Exception e) { e.printStackTrace(); }
        }
        return resultado;
    }
}
