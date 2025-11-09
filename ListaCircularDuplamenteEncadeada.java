public class ListaCircularDuplamenteEncadeada<T extends Comparable<T>> {
    private class No {
        T dado;
        No prox, ant;
        No(T d) { dado = d; prox = ant = this; }
    }

    private No cabeca;

    public ListaCircularDuplamenteEncadeada() { cabeca = null; }

    public boolean estaVazia() { return cabeca == null; }

    // a) contar elementos
    public int contar() {
        if (estaVazia()) return 0;
        int c = 0;
        No aux = cabeca;
        do {
            c++;
            aux = aux.prox;
        } while (aux != cabeca);
        return c;
    }

    // b) inserir à esquerda da cabeça
    public void inserirEsquerdaCabeca(T valor) {
        No novo = new No(valor);
        if (estaVazia()) {
            cabeca = novo;
        } else {
            No ultimo = cabeca.ant;
            ultimo.prox = novo;
            novo.ant = ultimo;
            novo.prox = cabeca;
            cabeca.ant = novo;
        }
    }

    // inserir no início
    public void inserirInicio(T valor) {
        inserirEsquerdaCabeca(valor);
        cabeca = cabeca.ant;
    }

    // c) concatenar
    public void concatenar(ListaCircularDuplamenteEncadeada<T> outra) {
        if (outra == null || outra.estaVazia()) return;
        if (this.estaVazia()) {
            this.cabeca = outra.cabeca;
            return;
        }

        No ultimo1 = cabeca.ant;
        No ultimo2 = outra.cabeca.ant;

        ultimo1.prox = outra.cabeca;
        outra.cabeca.ant = ultimo1;

        ultimo2.prox = cabeca;
        cabeca.ant = ultimo2;
    }

    // d) intercalar listas ordenadas
    public static <T extends Comparable<T>> ListaCircularDuplamenteEncadeada<T> intercalarOrdenadas(
            ListaCircularDuplamenteEncadeada<T> l1, ListaCircularDuplamenteEncadeada<T> l2) {
        ListaCircularDuplamenteEncadeada<T> nova = new ListaCircularDuplamenteEncadeada<>();
        if (l1.estaVazia() && l2.estaVazia()) return nova;

        No a = l1.cabeca, b = l2.cabeca;
        int na = l1.contar(), nb = l2.contar();
        int i = 0, j = 0;

        while (i < na || j < nb) {
            if (i < na && (j >= nb || a.dado.compareTo(b.dado) <= 0)) {
                nova.inserirEsquerdaCabeca(a.dado);
                a = a.prox;
                i++;
            } else {
                nova.inserirEsquerdaCabeca(b.dado);
                b = b.prox;
                j++;
            }
        }
        return nova;
    }

    // e) cópia
    public ListaCircularDuplamenteEncadeada<T> copiar() {
        ListaCircularDuplamenteEncadeada<T> copia = new ListaCircularDuplamenteEncadeada<>();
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
        ListaCircularDuplamenteEncadeada<Integer> l1 = new ListaCircularDuplamenteEncadeada<>();
        l1.inserirInicio(3);
        l1.inserirInicio(2);
        l1.inserirInicio(1);
        System.out.println("L1: " + l1);

        ListaCircularDuplamenteEncadeada<Integer> l2 = new ListaCircularDuplamenteEncadeada<>();
        l2.inserirInicio(6);
        l2.inserirInicio(5);
        l2.inserirInicio(4);
        System.out.println("L2: " + l2);

        l1.concatenar(l2);
        System.out.println("Concatenada: " + l1);
    }
}