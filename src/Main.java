// ─── NÓ DA ÁRVORE ───────────────────────────────────────────────
class No {
    int valor;
    No filhoEsquerdo;
    No filhoDireito;

    public No(int valor) {
        this.valor = valor;
        this.filhoEsquerdo = null;
        this.filhoDireito = null;
    }
}

// ─── ÁRVORE BINÁRIA ─────────────────────────────────────────────
class ArvoreBinaria {
    No raiz;

    public ArvoreBinaria() {
        this.raiz = null;
    }

    // ── INSERIR NÓ ──────────────────────────────────────────────
    public void inserir(int valor) {
        No novoNo = new No(valor);
        if (raiz == null) {
            raiz = novoNo;
        } else {
            inserirNo(raiz, novoNo);
        }
    }

    private void inserirNo(No raiz, No novoNo) {
        if (novoNo.valor < raiz.valor) {
            if (raiz.filhoEsquerdo == null) {
                raiz.filhoEsquerdo = novoNo;
            } else {
                inserirNo(raiz.filhoEsquerdo, novoNo);
            }
        } else {
            if (raiz.filhoDireito == null) {
                raiz.filhoDireito = novoNo;
            } else {
                inserirNo(raiz.filhoDireito, novoNo);
            }
        }
    }

    // ── PERCURSO EM ORDEM (Esquerda → Raiz → Direita) ───────────
    public void emOrdem(No no) {
        if (no != null) {
            emOrdem(no.filhoEsquerdo);
            System.out.print(no.valor + " ");
            emOrdem(no.filhoDireito);
        }
    }

    // ── PERCURSO PRÉ-ORDEM (Raiz → Esquerda → Direita) ──────────
    public void preOrdem(No no) {
        if (no != null) {
            System.out.print(no.valor + " ");
            preOrdem(no.filhoEsquerdo);
            preOrdem(no.filhoDireito);
        }
    }

    // ── PERCURSO PÓS-ORDEM (Esquerda → Direita → Raiz) ──────────
    public void posOrdem(No no) {
        if (no != null) {
            posOrdem(no.filhoEsquerdo);
            posOrdem(no.filhoDireito);
            System.out.print(no.valor + " ");
        }
    }

    // ── BUSCA BINÁRIA ────────────────────────────────────────────
    public boolean buscar(No no, int valor) {
        if (no == null) {
            return false;
        }
        if (valor == no.valor) {
            return true;
        } else if (valor < no.valor) {
            return buscar(no.filhoEsquerdo, valor);
        } else {
            return buscar(no.filhoDireito, valor);
        }
    }
}

// ─── MAIN ────────────────────────────────────────────────────────
public class Main {
    public static void main(String[] args) {

        ArvoreBinaria arvore = new ArvoreBinaria();

        // Inserindo os nós conforme a árvore do exercício
        arvore.inserir(8);
        arvore.inserir(3);
        arvore.inserir(10);
        arvore.inserir(1);
        arvore.inserir(6);
        arvore.inserir(14);
        arvore.inserir(4);
        arvore.inserir(7);
        arvore.inserir(13);

        // ── EXERCÍCIO 1: Percursos ───────────────────────────────
        System.out.println("=== EXERCÍCIO 1 - PERCURSOS ===\n");

        System.out.print("Em-Ordem:   ");
        arvore.emOrdem(arvore.raiz);
        System.out.println();

        System.out.print("Pré-Ordem:  ");
        arvore.preOrdem(arvore.raiz);
        System.out.println();

        System.out.print("Pós-Ordem:  ");
        arvore.posOrdem(arvore.raiz);
        System.out.println();

        // ── EXERCÍCIO 2: Busca Binária ───────────────────────────
        System.out.println("\n=== EXERCÍCIO 2 - BUSCA BINÁRIA ===\n");

        int[] buscas = {2, 6, 13, 18};
        for (int valor : buscas) {
            boolean encontrado = arvore.buscar(arvore.raiz, valor);
            System.out.println("Busca pelo elemento " + valor + ": "
                    + (encontrado ? "Encontrado!" : "Não encontrado!"));
        }
    }
}
