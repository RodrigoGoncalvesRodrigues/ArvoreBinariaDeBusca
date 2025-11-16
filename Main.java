package Aula19;

public class Main {
    public static void main(String[] args) {
        ArvoreBinariaBusca arv = new ArvoreBinariaBusca();

        arv.inserir(20);
        arv.inserir(30);
        arv.inserir(10);
        arv.inserir(40);
        arv.inserir(5);
        arv.inserir(60);
        arv.inserir(50);
        arv.inserir(9);

        arv.imprimirEmOrdem();
        arv.imprimirEmPosOrdem();
        arv.imprimirEmPreOrdem();

        System.out.println("\nBuscar 40: " + arv.buscar(40));
        System.out.println("Buscar 90: " + arv.buscar(90));

        System.out.println("\nAltura da árvore: " + arv.altura());

        System.out.println("Total de nós: " + arv.contarNos());

        System.out.println("Total de folhas: " + arv.contarFolhas());

        System.out.println("\nProfundidade do nó 5: " + arv.profundidade(5));

        arv.remover(70);


    }
}
