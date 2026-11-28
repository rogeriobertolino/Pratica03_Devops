import java.util.Locale;

public class Produto {

    String nome;
    double preco;
    int quantidade;

    public void mostrarDetalhes() {
        System.out.println("Produto: " + nome);
        System.out.println(String.format(Locale.US, "Preço: R$ %.2f", preco));
        System.out.println("Quantidade: " + quantidade);
    }
}
