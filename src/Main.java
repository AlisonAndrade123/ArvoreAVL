public class Main {

    public static void main(String[] args) {
        Arvore arvore = new Arvore();

        System.out.println("--- Inserindo Elementos para Forçar Balanceamento ---");
        arvore.inserir(10);
        arvore.inserir(20);
        arvore.inserir(30);
        arvore.inserir(40);
        arvore.inserir(50);
        arvore.inserir(25);
        arvore.percorrerEmOrdem();

        System.out.println("\n--- Analisando Raiz ---");
        No raiz = arvore.getRaiz();
        System.out.println("Valor da Raiz: " + raiz.getValor());
        System.out.println("Altura da Raiz: " + arvore.calcularAltura(raiz));
        System.out.println("FB da Raiz: " + arvore.calcularFB(raiz));

        System.out.println("\n--- Removendo Elementos ---");
        arvore.remover(40);
        arvore.percorrerEmOrdem();
    }
}