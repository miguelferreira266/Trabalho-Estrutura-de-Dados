package dao;

import estruturas.Fila;
import estruturas.ListaEncadeada;
import model.Disciplina;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class DisciplinaDAO {

    private static final String ARQUIVO = "disciplinas.csv";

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
                    lista.adicionarFim(new Disciplina(v[0].trim(), v[1].trim(),
                            v[2].trim(), v[3].trim(), v[4].trim(), v[5].trim()));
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

    public void cadastrar(Disciplina d) throws Exception {
        if (buscarPorCodigo(d.codigoDisciplina) != null)
            throw new Exception("Já existe uma disciplina com o código: " + d.codigoDisciplina);
        File arq = new File(ARQUIVO);
        PrintWriter pw = new PrintWriter(new FileWriter(arq, arq.exists()));
        pw.print(d.toString() + "\r\n");
        pw.flush(); pw.close();
    }

    public Disciplina buscarPorCodigo(String codigo) {
        ListaEncadeada lista = carregar();
        for (int i = 0; i < lista.tamanho(); i++) {
            try {
                Disciplina d = (Disciplina) lista.obter(i);
                if (d.codigoDisciplina.equals(codigo)) return d;
            } catch (Exception e) { e.printStackTrace(); }
        }
        return null;
    }

    public boolean atualizar(Disciplina atualizado) {
        ListaEncadeada lista = carregar();
        for (int i = 0; i < lista.tamanho(); i++) {
            try {
                Disciplina d = (Disciplina) lista.obter(i);
                if (d.codigoDisciplina.equals(atualizado.codigoDisciplina)) {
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
                Disciplina d = (Disciplina) lista.obter(i);
                if (d.codigoDisciplina.equals(codigo)) {
                    lista.remover(i);
                    salvar(lista);
                    return true;
                }
            } catch (Exception e) { e.printStackTrace(); }
        }
        return false;
    }

    public List<Disciplina> listarPorCurso(String codigoCurso) {
        List<Disciplina> resultado = new ArrayList<>();
        ListaEncadeada lista = carregar();
        for (int i = 0; i < lista.tamanho(); i++) {
            try {
                Disciplina d = (Disciplina) lista.obter(i);
                if (d.codigoCurso.equals(codigoCurso)) resultado.add(d);
            } catch (Exception e) { e.printStackTrace(); }
        }
        return resultado;
    }

    public void removerPorCurso(String codigoCurso) {
        ListaEncadeada lista = carregar();
        ListaEncadeada nova  = new ListaEncadeada();
        for (int i = 0; i < lista.tamanho(); i++) {
            try {
                Disciplina d = (Disciplina) lista.obter(i);
                if (!d.codigoCurso.equals(codigoCurso)) nova.adicionarFim(d);
            } catch (Exception e) { e.printStackTrace(); }
        }
        salvar(nova);
    }
}
