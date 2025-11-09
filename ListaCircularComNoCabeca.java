public class ListaCircularComNoCabeca<T extends Comparable<T>> {
    private class No {
        T dado;
        No prox;
        No(T d) { dado = d; }
    }

    private No cabeca; // nó cabeça (sentinela)

    public ListaCircularComNoCabeca() {
        cabeca = new No(null);
        cabeca.prox = cabeca; // lista vazia aponta para si
    }

    public boolean estaVazia() { return cabeca.prox == cabeca; }

    // a) contar
    public int contar() {
        int c = 0;
        No aux = cabeca.prox;
        while (aux != cabeca) {
            c++;
            aux = aux.prox;
        }
        return c;
    }

    // b) inserir à esquerda da cabeça (antes do primeiro)
    public void inserirAntesCabeca(T valor) {
        No novo = new No(valor);
        No aux = cabeca;
        while (aux.prox != cabeca)
            aux = aux.prox;
        aux.prox = novo;
        novo.prox = cabeca;
    }

    // inserir após cabeça (no início)
    public void inserirDepoisCabeca(T valor) {
        No novo = new No(valor);
        novo.prox = cabeca.prox;
        cabeca.prox = novo;
    }

    // c) concatenar
    public void concatenar(ListaCircularComNoCabeca<T> outra) {
        if (outra == null || outra.estaVazia()) return;

        No aux = cabeca;
        while (aux.prox != cabeca)
            aux = aux.prox;

        No cur = outra.cabeca.prox;
        while (cur != outra.cabeca) {
            No novo = new No(cur.dado);
            aux.prox = novo;
            aux = novo;
            cur = cur.prox;
        }
        aux.prox = cabeca;
    }

    // d) intercalar duas listas ordenadas
    public static <T extends Comparable<T>> ListaCircularComNoCabeca<T> intercalarOrdenadas(
            ListaCircularComNoCabeca<T> l1, ListaCircularComNoCabeca<T> l2) {
        ListaCircularComNoCabeca<T> nova = new ListaCircularComNoCabeca<>();
        No a = l1.cabeca.prox;
        No b = l2.cabeca.prox;
        while (a != l1.cabeca || b != l2.cabeca) {
            if (a != l1.cabeca && (b == l2.cabeca || a.dado.compareTo(b.dado) <= 0)) {
                nova.inserirAntesCabeca(a.dado);
                a = a.prox;
            } else {
                nova.inserirAntesCabeca(b.dado);
                b = b.prox;
            }
        }
        return nova;
    }

    // e) cópia
    public ListaCircularComNoCabeca<T> copiar() {
        ListaCircularComNoCabeca<T> copia = new ListaCircularComNoCabeca<>();
        No aux = cabeca.prox;
        while (aux != cabeca) {
            copia.inserirAntesCabeca(aux.dado);
            aux = aux.prox;
        }
        return copia;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("[");
        No aux = cabeca.prox;
        while (aux != cabeca) {
            sb.append(aux.dado);
            aux = aux.prox;
            if (aux != cabeca) sb.append(", ");
        }
        sb.append("]");
        return sb.toString();
    }

    // teste rápido
    public static void main(String[] args) {
        ListaCircularComNoCabeca<Integer> lista = new ListaCircularComNoCabeca<>();
        lista.inserirDepoisCabeca(1);
        lista.inserirDepoisCabeca(2);
        lista.inserirDepoisCabeca(3);
        System.out.println("Lista: " + lista + " -> " + lista.contar() + " elementos");

        ListaCircularComNoCabeca<Integer> copia = lista.copiar();
        System.out.println("Cópia: " + copia);
    }
}
