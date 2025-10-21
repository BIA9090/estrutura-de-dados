import java.util.Scanner;

class Produto {
    int codigo;
    String nome;
    Produto esquerda, direita;

    public Produto(int codigo, String nome) {
        this.codigo = codigo;
        this.nome = nome;
        this.esquerda = null;
        this.direita = null;
    }
}

class CatalogoProdutos {
    Produto raiz;

    // Inserir produto mantendo a ordem
    public void inserir(int codigo, String nome) {
        raiz = inserirRec(raiz, codigo, nome);
    }

    private Produto inserirRec(Produto atual, int codigo, String nome) {
        if (atual == null) {
            return new Produto(codigo, nome);
        }
        if (codigo < atual.codigo) {
            atual.esquerda = inserirRec(atual.esquerda, codigo, nome);
        } else if (codigo > atual.codigo) {
            atual.direita = inserirRec(atual.direita, codigo, nome);
        } else {
            System.out.println("Código já existente!");
        }
        return atual;
    }

    // Listar produtos em ordem crescente de código
    public void listarEmOrdem() {
        System.out.println("Produtos em ordem crescente:");
        listarEmOrdemRec(raiz);
    }

    private void listarEmOrdemRec(Produto atual) {
        if (atual != null) {
            listarEmOrdemRec(atual.esquerda);
            System.out.println("Código: " + atual.codigo + " | Nome: " + atual.nome);
            listarEmOrdemRec(atual.direita);
        }
    }

    // Encontrar produto com menor código
    public void menorCodigo() {
        Produto atual = raiz;
        if (atual == null) {
            System.out.println("Catálogo vazio.");
            return;
        }
        while (atual.esquerda != null) {
            atual = atual.esquerda;
        }
        System.out.println("Menor código: " + atual.codigo + " | Produto: " + atual.nome);
    }

    // Encontrar produto com maior código
    public void maiorCodigo() {
        Produto atual = raiz;
        if (atual == null) {
            System.out.println("Catálogo vazio.");
            return;
        }
        while (atual.direita != null) {
            atual = atual.direita;
        }
        System.out.println("Maior código: " + atual.codigo + " | Produto: " + atual.nome);
    }
}

public class Main {
    public static void main(String[] args) {
        CatalogoProdutos catalogo = new CatalogoProdutos();
        Scanner sc  = new Scanner(System.in);
        int opcao;

        do {
            System.out.println("\n--- Catálogo de Produtos ---");
            System.out.println("1 - Inserir produto");
            System.out.println("2 - Listar produtos (ordem crescente)");
            System.out.println("3 - Mostrar produto com menor código");
            System.out.println("4 - Mostrar produto com maior código");
            System.out.println("0 - Sair");
            System.out.print("Escolha: ");
            opcao = sc.nextInt();
            sc.nextLine(); // limpar buffer

            switch (opcao) {
                case 1:
                    System.out.print("Código: ");
                    int codigo = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Nome: ");
                    String nome = sc.nextLine();
                    catalogo.inserir(codigo, nome);
                    break;
                case 2:
                    catalogo.listarEmOrdem();
                    break;
                case 3:
                    catalogo.menorCodigo();
                    break;
                case 4:
                    catalogo.maiorCodigo();
                    break;
                case 0:
                    System.out.println("Encerrando...");
                    break;
                default:
                    System.out.println("Opção inválida!");
            }
        } while (opcao != 0);
        sc.close();
    }
}
