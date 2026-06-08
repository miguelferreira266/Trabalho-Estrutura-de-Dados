package dao;

import estruturas.Fila;
import estruturas.ListaEncadeada;
import model.Curso;

import java.io.*;

public class CursoDAO {

    private static final String ARQUIVO = "cursos.csv";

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
                    lista.adicionarFim(new Curso(v[0].trim(), v[1].trim(), v[2].trim()));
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

    public void cadastrar(Curso c) throws Exception {
        if (buscarPorCodigo(c.codigoCurso) != null)
            throw new Exception("Já existe um curso com o código: " + c.codigoCurso);
        File arq = new File(ARQUIVO);
        PrintWriter pw = new PrintWriter(new FileWriter(arq, arq.exists()));
        pw.print(c.toString() + "\r\n");
        pw.flush(); pw.close();
    }

    public Curso buscarPorCodigo(String codigo) {
        ListaEncadeada lista = carregar();
        for (int i = 0; i < lista.tamanho(); i++) {
            try {
                Curso c = (Curso) lista.obter(i);
                if (c.codigoCurso.equals(codigo)) return c;
            } catch (Exception e) { e.printStackTrace(); }
        }
        return null;
    }

    public boolean atualizar(Curso atualizado) {
        ListaEncadeada lista = carregar();
        for (int i = 0; i < lista.tamanho(); i++) {
            try {
                Curso c = (Curso) lista.obter(i);
                if (c.codigoCurso.equals(atualizado.codigoCurso)) {
                    lista.substituir(i, atualizado);
                    salvar(lista);
                    return true;
                }
            } catch (Exception e) { e.printStackTrace(); }
        }
        return false;
    }

    public boolean remover(String codigo) {
        ListaEncadeada lista = carregar();
        for (int i = 0; i < lista.tamanho(); i++) {
            try {
                Curso c = (Curso) lista.obter(i);
                if (c.codigoCurso.equals(codigo)) {
                    lista.remover(i);
                    salvar(lista);
                    return true;
                }
            } catch (Exception e) { e.printStackTrace(); }
        }
        return false;
    }
}
