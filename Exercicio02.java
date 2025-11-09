import java.util.Scanner;

public class Exercicio02 {
    private class No {
        int dado;
        No proximo;
        No anterior;

        public No(int dado) {
            this.dado = dado;
            this.proximo = null;
            this.anterior = null;
        }
    }

    No noCabeca;

    public Exercicio02() {
        noCabeca = new No(-1);  
        noCabeca.proximo = noCabeca;
        noCabeca.anterior = noCabeca;
    }

    public void inserir(int valor) {
        No novoNo = new No(valor);
        No ultimo = noCabeca.anterior;

        ultimo.proximo = novoNo;
        novoNo.anterior = ultimo;

        novoNo.proximo = noCabeca;
        noCabeca.anterior = novoNo;
    }

    public boolean buscar(int valor) {
        No atual = noCabeca.proximo;

        while (atual != noCabeca) {
            if (atual.dado == valor){
                return true;
            }
            atual = atual.proximo;
        }
        return false;
    }

    public boolean remover(int valor) {
        No atual = noCabeca.proximo;

        while (atual != noCabeca) {
            if (atual.dado == valor) {
                atual.anterior.proximo = atual.proximo;
                atual.proximo.anterior = atual.anterior;
                return true;
            }
            atual = atual.proximo;
        }
        return false; 
    }

    public boolean estaVazia() {
        return noCabeca.proximo == noCabeca;
    }

    public void imprimir() {
        System.out.print("[ ");
        No atual = noCabeca.proximo;
        while (atual != noCabeca) {
            System.out.print(atual.dado);
            if (atual.proximo != noCabeca) System.out.print(" ");
            atual = atual.proximo;
        }
        System.out.println(" ]");
    }

    public static void main(String[] args) {
        Exercicio02 lista = new Exercicio02();
        Scanner ler = new Scanner(System.in);

        while(true){
            System.out.println("Digite os números a serem inseridos!");
            int num = ler.nextInt();
            System.out.println("-------------------------------------------------------------");
            lista.inserir(num);
            System.out.println("Deseja adicionar mais itens à lista? Se sim, digite 1 ou qualquer número acima de 0, caso contrário, 0.");
            int opcao = ler.nextInt();
            System.out.println("-------------------------------------------------------------");
            if (opcao == 0){
                break;
            }

        }

        System.out.print("Ver itens adicionados na lista: ");
        lista.imprimir();
        System.out.println("-------------------------------------------------------------");
        System.out.print("Busque um número na lista! > ");
        
        while(true){
            int num6 = ler.nextInt();
            System.out.println("-------------------------------------------------------------");
            System.out.println("Buscar " + num6 + ": " + lista.buscar(num6));
            System.out.println("-------------------------------------------------------------");
            System.out.println("Deseja continuar a pesquisa ou encerrá-la? Se continuar, digite 1, caso contrário, 0");
            int opcao = ler.nextInt();
            if (opcao == 0){
                break;
            }            
        }

        System.out.println("-------------------------------------------------------------");

        while (!lista.estaVazia()) {
            if (lista.estaVazia()) {
                System.out.println("A lista está vazia.");
                break;
            }

            System.out.print("Digite número a ser removido: ");
            int num3 = ler.nextInt();
            System.out.println("-------------------------------------------------------------");
            boolean removido = lista.remover(num3);
            System.out.println("Número removido > " + num3 + ": " + removido);
            System.out.println("-------------------------------------------------------------");
            System.out.print("Lista após remoção: ");
            lista.imprimir();
            System.out.println("-------------------------------------------------------------");
            System.out.println("Deseja continuar a remover itens na lista? Se sim, digite 1 ou qualquer número acima de 0, caso contrário 0.");
            int opcao = ler.nextInt();
            System.out.println("-------------------------------------------------------------");

            if (opcao == 0){
                break;
            }  
        }
        ler.close();
    }
}

