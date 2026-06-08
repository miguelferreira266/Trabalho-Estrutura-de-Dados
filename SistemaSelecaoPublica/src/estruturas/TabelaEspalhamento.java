package estruturas;

import java.util.ArrayList;
import java.util.List;


public class TabelaEspalhamento {
    private static final int CAPACIDADE = 101; 

    private String[]   chaves;
    private Object[]   valores;
    private int        tamanho;

    public TabelaEspalhamento() {
        chaves  = new String[CAPACIDADE];
        valores = new Object[CAPACIDADE];
        tamanho = 0;
    }

    
    private int hash(String chave) {
        int h = 0;
        for (int i = 0; i < chave.length(); i++)
            h = (h * 31 + chave.charAt(i)) % CAPACIDADE;
        return Math.abs(h);
    }

    public void inserir(String chave, Object valor) {
        int idx = hash(chave), tentativas = 0;
        while (chaves[idx] != null && !chaves[idx].equals(chave)) {
            idx = (idx + 1) % CAPACIDADE;
            if (++tentativas == CAPACIDADE) throw new RuntimeException("Tabela cheia!");
        }
        if (chaves[idx] == null) tamanho++;
        chaves[idx]  = chave;
        valores[idx] = valor;
    }

    public Object buscar(String chave) {
        int idx = hash(chave), tentativas = 0;
        while (chaves[idx] != null) {
            if (chaves[idx].equals(chave)) return valores[idx];
            idx = (idx + 1) % CAPACIDADE;
            if (++tentativas == CAPACIDADE) break;
        }
        return null;
    }

    public List<String> listarChaves() {
        List<String> lista = new ArrayList<>();
        for (int i = 0; i < CAPACIDADE; i++)
            if (chaves[i] != null) lista.add(chaves[i]);
        return lista;
    }

    public int tamanho() { return tamanho; }
}
