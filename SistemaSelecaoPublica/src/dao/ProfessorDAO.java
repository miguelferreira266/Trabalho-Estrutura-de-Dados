package dao;

import estruturas.Fila;
import estruturas.ListaEncadeada;
import model.Professor;

import java.io.*;

public class ProfessorDAO {

    private static final String ARQUIVO = "professor.csv";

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
                    lista.adicionarFim(new Professor(v[0].trim(), v[1].trim(),
                            v[2].trim(), Integer.parseInt(v[3].trim())));
                }
                linha = br.readLine();
            }
            br.close();
        } catch (Exception e) { e.printStackTrace(); }
        return lista;
    }

    public Fila carregarFila() {
        Fila fila = new Fila();
        ListaEncadeada lista = carregar();
        for (int i = 0; i < lista.tamanho(); i++) {
            try { fila.enfileirar(lista.obter(i)); } catch (Exception e) { e.printStackTrace(); }
        }
        return fila;
    }

    public void salvar(ListaEncadeada lista) {
        try {
            PrintWriter pw = new PrintWriter(new FileWriter(new File(ARQUIVO), false));
            for (int i = 0; i < lista.tamanho(); i++)
                pw.print(lista.obter(i).toString() + "\r\n");
            pw.flush(); pw.close();
        } catch (Exception e) { e.printStackTrace(); }
    }

    public void cadastrar(Professor p) throws Exception {
        if (buscarPorCpf(p.cpf) != null)
            throw new Exception("Já existe um professor com o CPF: " + p.cpf);
        File arq = new File(ARQUIVO);
        PrintWriter pw = new PrintWriter(new FileWriter(arq, arq.exists()));
        pw.print(p.toString() + "\r\n");
        pw.flush(); pw.close();
    }

    public Professor buscarPorCpf(String cpf) {
        ListaEncadeada lista = carregar();
        for (int i = 0; i < lista.tamanho(); i++) {
            try {
                Professor p = (Professor) lista.obter(i);
                if (p.cpf.equals(cpf)) return p;
            } catch (Exception e) { e.printStackTrace(); }
        }
        return null;
    }

    public boolean atualizar(Professor atualizado) {
        ListaEncadeada lista = carregar();
        for (int i = 0; i < lista.tamanho(); i++) {
            try {
                Professor p = (Professor) lista.obter(i);
                if (p.cpf.equals(atualizado.cpf)) {
                    lista.substituir(i, atualizado);
                    salvar(lista);
                    return true;
                }
            } catch (Exception e) { e.printStackTrace(); }
        }
        return false;
    }

    public boolean remover(String cpf) {
        ListaEncadeada lista = carregar();
        for (int i = 0; i < lista.tamanho(); i++) {
            try {
                Professor p = (Professor) lista.obter(i);
                if (p.cpf.equals(cpf)) {
                    lista.remover(i);
                    salvar(lista);
                    return true;
                }
            } catch (Exception e) { e.printStackTrace(); }
        }
        return false;
    }
}
