package estruturas;


public class ListaEncadeada {
    private No  cabeca;
    private int tamanho;

    public ListaEncadeada() {
        cabeca   = null;
        tamanho  = 0;
    }

    
    public void adicionarFim(Object dado) {
        No novo = new No(dado);
        if (cabeca == null) {
            cabeca = novo;
        } else {
            No atual = cabeca;
            while (atual.proximo != null) atual = atual.proximo;
            atual.proximo = novo;
        }
        tamanho++;
    }

    
    public void adicionarInicio(Object dado) {
        No novo = new No(dado);
        novo.proximo = cabeca;
        cabeca = novo;
        tamanho++;
    }

    
    public Object obter(int posicao) throws Exception {
        if (posicao < 0 || posicao >= tamanho)
            throw new Exception("Posição inválida: " + posicao);
        No atual = cabeca;
        for (int i = 0; i < posicao; i++) atual = atual.proximo;
        return atual.dado;
    }

    
    public boolean remover(int posicao) {
        if (posicao < 0 || posicao >= tamanho) return false;
        if (posicao == 0) {
            cabeca = cabeca.proximo;
        } else {
            No anterior = cabeca;
            for (int i = 0; i < posicao - 1; i++) anterior = anterior.proximo;
            anterior.proximo = anterior.proximo.proximo;
        }
        tamanho--;
        return true;
    }

    
    public boolean substituir(int posicao, Object novoDado) {
        if (posicao < 0 || posicao >= tamanho) return false;
        No atual = cabeca;
        for (int i = 0; i < posicao; i++) atual = atual.proximo;
        atual.dado = novoDado;
        return true;
    }

    public int     tamanho()   { return tamanho; }
    public boolean estaVazia() { return cabeca == null; }
}
