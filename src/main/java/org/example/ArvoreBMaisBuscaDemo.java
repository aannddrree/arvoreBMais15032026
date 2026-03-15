package org.example;

public class ArvoreBMaisBuscaDemo {

    public static void main(String[] args) {
        int valorBuscado = 25;

        buscar(valorBuscado);
    }

    public static void buscar(int valor) {
        // raiz da árvore
        int[] raiz = {20, 40};

        // folhas
        int[] folhaEsquerda = {5, 10, 15};
        int[] folhaMeio = {20, 25, 30};
        int[] folhaDireita = {40, 45, 50};

        System.out.println("=== BUSCA EM ÁRVORE B+ ===");
        System.out.println("Valor procurado: " + valor);
        System.out.println();

        // Passo 1: olhar a raiz
        System.out.println("1. Olhando a raiz: [20 | 40]");

        int[] folhaEscolhida;

        // Passo 2: decidir o intervalo
        if (valor < raiz[0]) {
            System.out.println("2. Como " + valor + " < 20, vamos para a folha da esquerda.");
            folhaEscolhida = folhaEsquerda;
            System.out.println("3. Descendo para a folha: [5 10 15]");
        } else if (valor >= raiz[0] && valor < raiz[1]) {
            System.out.println("2. Como 20 <= " + valor + " < 40, vamos para a folha do meio.");
            folhaEscolhida = folhaMeio;
            System.out.println("3. Descendo para a folha: [20 25 30]");
        } else {
            System.out.println("2. Como " + valor + " >= 40, vamos para a folha da direita.");
            folhaEscolhida = folhaDireita;
            System.out.println("3. Descendo para a folha: [40 45 50]");
        }

        System.out.println();

        // Passo 3: procurar dentro da folha
        boolean encontrou = false;

        for (int i = 0; i < folhaEscolhida.length; i++) {
            System.out.println("4. Verificando valor " + folhaEscolhida[i]);

            if (folhaEscolhida[i] == valor) {
                encontrou = true;
                System.out.println("5. Valor encontrado!");
                break;
            }
        }

        if (!encontrou) {
            System.out.println("5. Valor não encontrado na folha.");
        }
    }
}