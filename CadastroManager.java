import java.util.List;

public class CadastroManager {
    private List<Produto> produtos;
    private final GerenciadorArquivos gerenciadorArquivos;

    public CadastroManager(GerenciadorArquivos gerenciadorArquivos) {
        this.gerenciadorArquivos = gerenciadorArquivos;
        this.produtos = gerenciadorArquivos.carregar();
    }

    public void adicionarProduto(String nome, int quantidade, double preco) {
        int id = gerarProximoId();

        Produto novo = new Produto(id, nome, quantidade, preco);
        produtos.add(novo);
        gerenciadorArquivos.salvar(produtos);
    }

    public List<Produto> obterTodos() {
        return this.produtos;
    }

    public Produto buscarPorId(int id) {
        for (Produto p : produtos) {
            if (p.getId() == id) {
                return p;
            }
        }
        return null;
    }

    public boolean atualizarProduto(int id, String novoNome, int novaQtd, double novoPreco) {
        Produto p = buscarPorId(id);
        if (p != null) {
            p.setNome(novoNome);
            p.setQuantidade(novaQtd);
            p.setPreco(novoPreco);
            gerenciadorArquivos.salvar(produtos);
            return true;
        }
        return false;
    }

    public boolean removerProduto(int id) {
        Produto p = buscarPorId(id);
        if (p != null) {
            produtos.remove(p);
            gerenciadorArquivos.salvar(produtos);
            return true;
        }
        return false;
    }

    private int gerarProximoId() {
        int maior = 0;
        for (Produto p : produtos) {
            if (p.getId() > maior) {
                maior = p.getId();
            }
        }
        return maior + 1;
    }
}