public class Exercicio01 {
    class No {
        int info;
        No anterior;
        No proximo;

        public No(int info) {
            this.info = info;
            this.anterior = null;
            this.proximo = null;
        }
    }

    No cabeca;
    No cauda;
    
    public Exercicio01() {
        this.cabeca = null;
        this.cauda = null;
    }

    public void incrementar(int info) {
        No novoNo = new No(info);
        if (cabeca == null) {
            cabeca = cauda = novoNo;
        } else {
            cauda.proximo = novoNo;
            novoNo.anterior = cauda;
            cauda = novoNo;
        }
    }

    public void imprimir() {
        System.out.print("[");
        No atual = cabeca;
        while (atual != null) {
            System.out.print(atual.info);
            if (atual.proximo != null) System.out.print(", ");
            atual = atual.proximo;
        }
        System.out.println("]");
    }

    public void juntar(Exercicio01 outra) {
        if (outra.cabeca == null) 
            return;
        if (this.cabeca == null) {
            this.cabeca = outra.cabeca;
            this.cauda = outra.cauda;
        } else {
            this.cauda.proximo = outra.cabeca;
            outra.cabeca.anterior = this.cauda;
            this.cauda = outra.cauda;
        }
    }

    public Exercicio01[] separarListas() {
        Exercicio01 lista1 = new Exercicio01();
        Exercicio01 lista2 = new Exercicio01();

        if (cabeca == null || cabeca.proximo == null) {
            lista1.cabeca = this.cabeca;
            lista1.cauda = this.cauda;
            return new Exercicio01[]{lista1, lista2};
        }

        No lento = cabeca;
        No rapido = cabeca;

        while (rapido != null && rapido.proximo != null) {
            lento = lento.proximo;
            rapido = rapido.proximo.proximo;
        }

        lista1.cabeca = cabeca;
        lista1.cauda = lento.anterior;
        lista2.cabeca = lento;
        lista2.cauda = cauda;

        if (lista1.cauda != null){
            lista1.cauda.proximo = null;
        }
        
        if (lista2.cabeca != null){
            lista2.cabeca.anterior = null;
        } 

        return new Exercicio01[]{lista1, lista2};
    }

    public static Exercicio01 intercalarListasOrdenadas(Exercicio01 l1, Exercicio01 l2) {
        Exercicio01 resultado = new Exercicio01();

        No p1 = l1.cabeca;
        No p2 = l2.cabeca;

        while (p1 != null && p2 != null) {
            if (p1.info <= p2.info) {
                resultado.incrementar(p1.info);
                p1 = p1.proximo;
            } else {
                resultado.incrementar(p2.info);
                p2 = p2.proximo;
            }
        }

        while (p1 != null) {
            resultado.incrementar(p1.info);
            p1 = p1.proximo;
        }

        while (p2 != null) {
            resultado.incrementar(p2.info);
            p2 = p2.proximo;
        }

        return resultado;
    }

    public void inverter() {
        No atual = cabeca;
        No temp = null;

        while (atual != null) {
            temp = atual.anterior;
            atual.anterior = atual.proximo;
            atual.proximo = temp;
            atual = atual.anterior;
        }

        if (temp != null) {
            cabeca = temp.anterior;
        }
    }

    public static void main(String[] args) {
        Exercicio01 lista1 = new Exercicio01();
        Exercicio01 lista3 = new Exercicio01();

        for (int i = 0; i <= 3; i++) {
            lista1.incrementar(i);
            lista3.incrementar(i);
        }

        Exercicio01 lista2 = new Exercicio01();
        Exercicio01 lista4 = new Exercicio01();
        for (int i = 4; i <= 6; i++) {
            lista2.incrementar(i);
            lista4.incrementar(i);
        }

        lista1.juntar(lista2);
        System.out.print("Concatenado: ");
        lista1.imprimir();

        Exercicio01[] divididas = lista1.separarListas();
        System.out.print("Primeira parte: ");
        divididas[0].imprimir();
        System.out.print("Segunda parte: ");
        divididas[1].imprimir();

        Exercicio01 intercalada = intercalarListasOrdenadas(lista3, lista4);
        System.out.print("Intercalado: ");
        intercalada.imprimir();
    }
}
