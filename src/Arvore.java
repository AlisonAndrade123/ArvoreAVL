public class Arvore {

    private No raiz;

    public Arvore() {
        this.raiz = null;
    }

    public int calcularAltura(No no) {
        if (no == null) {
            return -1;
        }
        int alturaEsq = calcularAltura(no.getEsquerda());
        int alturaDir = calcularAltura(no.getDireita());
        return Math.max(alturaEsq, alturaDir) + 1;
    }

    public int calcularFB(No no) {
        if (no == null) {
            return 0;
        }
        return calcularAltura(no.getEsquerda()) - calcularAltura(no.getDireita());
    }

    private No rotacaoDireita(No y) {
        No x = y.getEsquerda();
        No T2 = x.getDireita();

        x.setDireita(y);
        y.setEsquerda(T2);

        if (T2 != null) {
            T2.setPai(y);
        }
        x.setPai(y.getPai());
        y.setPai(x);

        if (x.getPai() == null) {
            this.raiz = x;
        }

        return x;
    }

    private No rotacaoEsquerda(No x) {
        No y = x.getDireita();
        No T2 = y.getEsquerda();

        y.setEsquerda(x);
        x.setDireita(T2);

        if (T2 != null) {
            T2.setPai(x);
        }
        y.setPai(x.getPai());
        x.setPai(y);

        if (y.getPai() == null) {
            this.raiz = y;
        }

        return y;
    }


    private No balancear(No no) {
        if (no == null) return null;

        int fb = calcularFB(no);

        if (fb > 1) {
            if (calcularFB(no.getEsquerda()) < 0) {
                no.setEsquerda(rotacaoEsquerda(no.getEsquerda()));
            }
            return rotacaoDireita(no);
        }

        if (fb < -1) {
            if (calcularFB(no.getDireita()) > 0) {
                no.setDireita(rotacaoDireita(no.getDireita()));
            }
            return rotacaoEsquerda(no);
        }

        return no;
    }


    public void inserir(int valor) {
        raiz = inserirRecursivo(raiz, valor);
    }

    private No inserirRecursivo(No noAtual, int valor) {
        if (noAtual == null) {
            return new No(valor);
        }

        if (valor < noAtual.getValor()) {
            No novoFilho = inserirRecursivo(noAtual.getEsquerda(), valor);
            noAtual.setEsquerda(novoFilho);
            novoFilho.setPai(noAtual);
        } else if (valor > noAtual.getValor()) {
            No novoFilho = inserirRecursivo(noAtual.getDireita(), valor);
            noAtual.setDireita(novoFilho);
            novoFilho.setPai(noAtual);
        }

        return balancear(noAtual);
    }

    public boolean buscar(int valor) {
        return buscarRecursivo(raiz, valor);
    }

    private boolean buscarRecursivo(No noAtual, int valor) {
        if (noAtual == null) return false;
        if (valor == noAtual.getValor()) return true;
        if (valor < noAtual.getValor()) return buscarRecursivo(noAtual.getEsquerda(), valor);
        return buscarRecursivo(noAtual.getDireita(), valor);
    }

    public void remover(int valor) {
        raiz = removerRecursivo(raiz, valor);
    }

    private No removerRecursivo(No noAtual, int valor) {
        if (noAtual == null) return null;

        if (valor < noAtual.getValor()) {
            No filhoEsq = removerRecursivo(noAtual.getEsquerda(), valor);
            noAtual.setEsquerda(filhoEsq);
            if (filhoEsq != null) filhoEsq.setPai(noAtual);
        } else if (valor > noAtual.getValor()) {
            No filhoDir = removerRecursivo(noAtual.getDireita(), valor);
            noAtual.setDireita(filhoDir);
            if (filhoDir != null) filhoDir.setPai(noAtual);
        } else {
            if (noAtual.getEsquerda() == null) {
                return noAtual.getDireita();
            } else if (noAtual.getDireita() == null) {
                return noAtual.getEsquerda();
            }

            int menorValorNaDireita = encontrarMenorValor(noAtual.getDireita());
            noAtual.valor = menorValorNaDireita;

            No filhoSubstituido = removerRecursivo(noAtual.getDireita(), menorValorNaDireita);
            noAtual.setDireita(filhoSubstituido);
            if (filhoSubstituido != null) filhoSubstituido.setPai(noAtual);
        }

        return balancear(noAtual);
    }

    private int encontrarMenorValor(No no) {
        return no.getEsquerda() == null ? no.getValor() : encontrarMenorValor(no.getEsquerda());
    }

    public void percorrerEmOrdem() {
        System.out.print("Em Ordem: ");
        percorrerEmOrdemRecursivo(raiz);
        System.out.println();
    }

    private void percorrerEmOrdemRecursivo(No no) {
        if (no != null) {
            percorrerEmOrdemRecursivo(no.getEsquerda());
            System.out.print(no.getValor() + "(" + (no.getPai() != null ? no.getPai().getValor() : "Raiz") + ") ");
            percorrerEmOrdemRecursivo(no.getDireita());
        }
    }

    public No getRaiz() {
        return raiz;
    }
}