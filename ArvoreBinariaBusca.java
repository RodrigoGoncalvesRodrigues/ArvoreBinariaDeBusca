package Aula19;

public class ArvoreBinariaBusca {
    No raiz;

    public ArvoreBinariaBusca() {
        raiz = null;
    }

    public void inserir(int valor) {
        raiz = inserirRecursivo(raiz,valor);
    }
    private No inserirRecursivo(No atual, int valor) {
        if(atual == null){
            atual = new No(valor);
            return atual;
        }
        if(valor < atual.valor){
            atual.esquerda = inserirRecursivo(atual.esquerda,valor);
        }
        else if(valor > atual.valor){
            atual.direita = inserirRecursivo(atual.direita,valor);
        }
        return atual;
    }

    public void remover(int valor) {
        raiz = removerRecursivo(raiz,valor);
    }

    private No buscarMenor(No atual) {
        while(atual.esquerda != null){
            atual = atual.esquerda;
        }
        return atual;
    }
    private No removerRecursivo(No atual,int valor) {
        if(atual == null){
            return raiz;
        }
        if(valor < atual.valor){
            atual.esquerda = removerRecursivo(atual.esquerda,valor);
        }
        else if(valor > atual.valor){
            atual.direita = removerRecursivo(atual.direita,valor);
        }
        else{
            if(atual.esquerda == null && atual.direita == null){
                return null;
            } else if (atual.esquerda == null) {
                return atual.direita;
            } else if (atual.direita == null) {
                return atual.esquerda;

            }
            else {
                No sucessor = buscarMenor(atual.direita);
                atual.valor = sucessor.valor;
                atual.direita = removerRecursivo(atual.direita,sucessor.valor);
            }
        }
        return atual;

    }

    public boolean buscar(int valor) {
        return  buscarRecursivo(raiz,valor);
    }
    private boolean buscarRecursivo(No no,int valor) {
        if(no == null){
            return false;
        }
        if(valor == no.valor) {
            return true;
        }
        if(valor < no.valor){
            return buscarRecursivo(no.esquerda,valor);
        }
        else {
            return buscarRecursivo(no.direita,valor);
        }
    }
    public void imprimirEmOrdem() {
        System.out.print("Em ordem: ");
        imprimirEmOrdemRecursivo(raiz);
        System.out.println();
    }

    private void imprimirEmOrdemRecursivo(No no) {
        if (no != null) {
            imprimirEmOrdemRecursivo(no.esquerda);
            System.out.print(no.valor + " ");
            imprimirEmOrdemRecursivo(no.direita);
        }
    }

    public void imprimirEmPreOrdem() {
        System.out.print("Em PreOrdem: ");
        imprimirEmOrdemRecursivo(raiz);
        System.out.println();
    }
    private void imprimirEmPreOrdemRecursivo(No no) {
        if (no != null) {

            System.out.println(no.valor + " ");
            imprimirEmPreOrdemRecursivo(no.esquerda);
            imprimirEmPreOrdemRecursivo(no.direita);
        }
    }
    public void imprimirEmPosOrdem() {
        System.out.print("Em PosOrdem: ");
        imprimirEmPosOrdemRecursivo(raiz);
        System.out.println();
    }
    private void imprimirEmPosOrdemRecursivo(No no) {
        if (no != null) {
            imprimirEmPosOrdemRecursivo(no.esquerda);
            imprimirEmPosOrdemRecursivo(no.direita);
            System.out.print(no.valor + " ");

        }
    }

    public int altura(){
        return  alturaRecursivo(raiz);
    }
    private int alturaRecursivo(No atual) {
        if (atual == null) {
            return -1;
        }
        int alturaEsquerda = alturaRecursivo(atual.esquerda);
        int alturaDireita = alturaRecursivo(atual.direita);
        return 1 + Math.max(alturaEsquerda, alturaDireita);

    }

    public int contarNos(){
        return contarNosRecursivo(raiz);
    }

    private int contarNosRecursivo(No atual) {
        if (atual == null) {
            return 0;
        } else {
            int alturaEsquerda = contarNosRecursivo(atual.esquerda);
            int alturaDireita = contarNosRecursivo(atual.direita);
            int contarNos = 1 + alturaEsquerda + alturaDireita;
            return contarNos;
        }
    }

    public int contarFolhas(){
        return contarFolhasRecursivo(raiz);
    }
    private int contarFolhasRecursivo(No atual) {
        int contarFolhas = 0;
        if (atual == null) {
            return 0;
        }
        if(atual.esquerda == null && atual.direita == null){
            return  1;
        }

        return contarFolhasRecursivo(atual.esquerda) + contarFolhasRecursivo(atual.direita) ;


    }

    public int profundidade(int valor){
        return profundidadeRecursiva(raiz,valor,0);
    }
    private int profundidadeRecursiva(No atual,int valor,int nivel) {
        if (atual == null )  {
            return -1;
        }
        if(atual.valor == valor){
            return nivel;
        }
        if(valor < atual.valor){
            return profundidadeRecursiva(atual.esquerda,valor ,nivel +1);
        }
        else {
            return profundidadeRecursiva(atual.direita,valor,nivel +1);
        }
    }



}
