package estruturas;


public class Fila {
    private No  frente;
    private No  tras;
    private int tamanho;

    public Fila() { frente = null; tras = null; tamanho = 0; }

    public void enfileirar(Object dado) {
        No novo = new No(dado);
        if (tras == null) { frente = tras = novo; }
        else { tras.proximo = novo; tras = novo; }
        tamanho++;
    }

    public Object desenfileirar() {
        if (frente == null) return null;
        Object dado = frente.dado;
        frente = frente.proximo;
        if (frente == null) tras = null;
        tamanho--;
        return dado;
    }

    public boolean estaVazia() { return frente == null; }
    public int     tamanho()   { return tamanho; }
}
