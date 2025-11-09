public class ListaEncadeadaCircular<T extends Comparable<T>> {
    private class No {
        T dado;
        No prox;
        No(T dado) { 
            this.dado = dado; 
            this.prox = this; // aponta para si mesmo
        }
    }

    private No cabeca; // primeiro elemento da lista

    public ListaEncadeadaCircular() {
        cabeca = null;
    }

    public boolean estaVazia() {
        return cabeca == null;
    }

    // a) contar número de elementos
    public int contar() {
        if (estaVazia()) return 0;
        int cont = 0;
        No aux = cabeca;
        do {
            cont++;
            aux = aux.prox;
        } while (aux != cabeca);
        return cont;
    }

    // b) inserir elemento à esquerda da cabeça (antes do primeiro)
    public void inserirEsquerdaCabeca(T valor) {
        No novo = new No(valor);
        if (estaVazia()) {
            cabeca = novo;
        } else {
            No ultimo = cabeca;
            while (ultimo.prox != cabeca)
                ultimo = ultimo.prox;
            ultimo.prox = novo;
            novo.prox = cabeca;
        }
    }

    // Inserir no início (novo vira cabeça)
    public void inserirInicio(T valor) {
        No novo = new No(valor);
        if (estaVazia()) {
            cabeca = novo;
        } else {
            No ultimo = cabeca;
            while (ultimo.prox != cabeca)
                ultimo = ultimo.prox;
            novo.prox = cabeca;
            ultimo.prox = novo;
            cabeca = novo;
        }
    }

    // c) concatenar duas listas circulares
    public void concatenar(ListaEncadeadaCircular<T> outra) {
        if (outra == null || outra.estaVazia()) return;

        if (this.estaVazia()) {
            this.cabeca = outra.cabeca;
            return;
        }

        No ultimo1 = this.cabeca;
        while (ultimo1.prox != this.cabeca)
            ultimo1 = ultimo1.prox;

        No ultimo2 = outra.cabeca;
        while (ultimo2.prox != outra.cabeca)
            ultimo2 = ultimo2.prox;

        ultimo1.prox = outra.cabeca;
        ultimo2.prox = this.cabeca;
    }

    // d) intercalar duas listas ordenadas
    public static <T extends Comparable<T>> ListaEncadeadaCircular<T> intercalarOrdenadas(
            ListaEncadeadaCircular<T> l1, ListaEncadeadaCircular<T> l2) {
        ListaEncadeadaCircular<T> nova = new ListaEncadeadaCircular<>();
        if (l1.estaVazia() && l2.estaVazia()) return nova;

        No a = l1.cabeca, b = l2.cabeca;
        int ca = l1.contar(), cb = l2.contar();

        for (int i = 0, j = 0; i < ca || j < cb; ) {
            if (i < ca && (j >= cb || a.dado.compareTo(b.dado) <= 0)) {
                nova.inserirEsquerdaCabeca(a.dado);
                a = a.prox; i++;
            } else {
                nova.inserirEsquerdaCabeca(b.dado);
                b = b.prox; j++;
            }
        }
        return nova;
    }

    // e) fazer cópia
    public ListaEncadeadaCircular<T> copiar() {
        ListaEncadeadaCircular<T> copia = new ListaEncadeadaCircular<>();
        if (estaVazia()) return copia;
        No aux = cabeca;
        do {
            copia.inserirEsquerdaCabeca(aux.dado);
            aux = aux.prox;
        } while (aux != cabeca);
        return copia;
    }

    @Override
    public String toString() {
        if (estaVazia()) return "[]";
        StringBuilder sb = new StringBuilder("[");
        No aux = cabeca;
        do {
            sb.append(aux.dado);
            aux = aux.prox;
            if (aux != cabeca) sb.append(", ");
        } while (aux != cabeca);
        sb.append("]");
        return sb.toString();
    }

    // teste rápido
    public static void main(String[] args) {
        ListaEncadeadaCircular<Integer> l1 = new ListaEncadeadaCircular<>();
        l1.inserirInicio(3);
        l1.inserirInicio(2);
        l1.inserirInicio(1);
        System.out.println("L1: " + l1 + " -> " + l1.contar() + " elementos");

        ListaEncadeadaCircular<Integer> l2 = new ListaEncadeadaCircular<>();
        l2.inserirInicio(6);
        l2.inserirInicio(5);
        l2.inserirInicio(4);
        System.out.println("L2: " + l2);

        l1.concatenar(l2);
        System.out.println("Concatenada: " + l1);

        ListaEncadeadaCircular<Integer> copia = l1.copiar();
        System.out.println("Cópia: " + copia);
    }
}