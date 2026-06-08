package estruturas;

import model.Professor;
import java.util.List;


public class Ordenacao {

    
    public static void bubbleSortProfessores(List<Professor> lista) {
        int n = lista.size();
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                if (lista.get(j).pontos < lista.get(j + 1).pontos) {
                    Professor tmp = lista.get(j);
                    lista.set(j, lista.get(j + 1));
                    lista.set(j + 1, tmp);
                }
            }
        }
    }
}
