import java.util.ArrayList;
import java.util.Scanner;

public class CartaoDeCredito implements Comparable<CartaoDeCredito> {
    private double valorProduto;
    private double limiteCredito;
    private String descricaoProduto;
    ArrayList<CartaoDeCredito> cartao = new ArrayList<CartaoDeCredito>();
    Scanner input = new Scanner(System.in);

    public CartaoDeCredito(double valorProduto, double limiteCredito, String descricaoProduto) {
        this.valorProduto = valorProduto;
        this.limiteCredito = limiteCredito;
        this.descricaoProduto = descricaoProduto;
    }

    public CartaoDeCredito() {
    }

    public void fazerCompra() {
        int opcao = 1;
        System.out.println("Qual é o limite do cartão de credito?: ");
        this.limiteCredito = input.nextDouble();
        input.nextLine();
        /// 2000

        do {
            switch(opcao) {
                case 1:
                    System.out.println("Qual é a descricao do produto?: ");
                    this.descricaoProduto = input.nextLine();
                    /// Sapato

                    System.out.println("Qual é valor do produto?: ");
                    this.valorProduto = input.nextDouble();
                    input.nextLine();
                    /// 200R$


                    /// 2100 e for maior que o credito
                    if (this.valorProduto > limiteCredito) {
                        System.out.println("Não foi possivel realizar a compra!");
                        System.out.println("Saldo atual: " + this.limiteCredito);
                    } else {
                        double novoSaldo = getLimiteCredito() - valorProduto;
                        setLimiteCredito(novoSaldo);
                        cartao.add(new CartaoDeCredito(valorProduto, limiteCredito, descricaoProduto));
                        System.out.println("Compra realizada com sucesso!");
                        System.out.println("Saldo atual: " + getLimiteCredito());
                        System.out.println();
                        mostrarLista();
                        System.out.println();
                    }
                    System.out.println("Deseja continuar a Compra? (1/0)");
                    opcao = input.nextInt();
                    input.nextLine();
                    break;
            }
        }while(opcao != 0);
    }

    public void mostrarLista() {
        for (CartaoDeCredito c : cartao) {
            System.out.println("Descrição do produto: " + c.getDescricaoProduto() + " | Valor do produto: " + c.getValorProduto());
        }
    }

    @Override
    public int compareTo(CartaoDeCredito outroValor) {
        return Double.valueOf(this.valorProduto).compareTo(Double.valueOf(outroValor.getValorProduto()));
    }

    public double getValorProduto() {
        return valorProduto;
    }

    public double getLimiteCredito() {
        return limiteCredito;
    }

    public void setLimiteCredito(double limiteCredito) {
        this.limiteCredito = limiteCredito;
    }

    public String getDescricaoProduto() {
        return descricaoProduto;
    }
}
