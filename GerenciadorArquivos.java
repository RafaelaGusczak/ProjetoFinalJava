import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

public class GerenciadorArquivos {
    private final String nomeArquivo;

    public GerenciadorArquivos(String nomeArquivo) {
        this.nomeArquivo = nomeArquivo;
    }

    // Grava os dados no formato CSV padronizado para planilhas
    public void salvar(List<Produto> produtos) {
        try (BufferedWriter escritor = new BufferedWriter(
                new OutputStreamWriter(new FileOutputStream(nomeArquivo), StandardCharsets.UTF_8))) {
            
            // Cabeçalho da planilha
            escritor.write("ID;Nome;Quantidade;Preço");
            escritor.newLine();

            // Grava cada produto separado por ponto e vírgula (;)
            for (Produto p : produtos) {
                String linha = p.getId() + ";" + p.getNome() + ";" + p.getQuantidade() + ";" + p.getPreco();
                escritor.write(linha);
                escritor.newLine();
            }
        } catch (IOException e) {
            System.out.println("[!] Erro ao salvar o arquivo: " + e.getMessage());
        }
    }

    // Lê o arquivo CSV e reconstrói os objetos Produto na memória
    public List<Produto> carregar() {
        List<Produto> listaCarregada = new ArrayList<>();
        try (BufferedReader leitor = new BufferedReader(
                new InputStreamReader(new FileInputStream(nomeArquivo), StandardCharsets.UTF_8))) {
            
            String linha;
            boolean primeiraLinha = true;

            while ((linha = leitor.readLine()) != null) {
                if (primeiraLinha) {
                    primeiraLinha = false; // Pula o cabeçalho (ID;Nome...)
                    continue;
                }
                if (!linha.trim().isEmpty()) {
                    String[] dados = linha.split(";");
                    int id = Integer.parseInt(dados[0].trim());
                    String nome = dados[1];
                    int qtd = Integer.parseInt(dados[2].trim());
                    double preco = Double.parseDouble(dados[3].trim());
                    
                    listaCarregada.add(new Produto(id, nome, qtd, preco));
                }
            }
        } catch (IOException e) {
            // Se o arquivo não existir ainda, retorna a lista vazia para o sistema iniciar
        }
        return listaCarregada;
    }
}