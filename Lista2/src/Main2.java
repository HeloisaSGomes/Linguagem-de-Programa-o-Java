import java.util.Scanner;

public class Main2 {
    public static void main(String[] args){
        String nome;
        int qtde, pagto;
        float preco;
        // entrada de dados
        Scanner entrada = new Scanner(System.in);
        System.out.println(" Digite o nome ");
        String nome = entrada.nextLine();
        System.out.println(" Digite o qtde ");
        qtde = entrada.nextInt();
        System.out.println(" Digite o preço informado");
        preco = entrada.nextFloat();
        System.out.println("Digite a forma de pagto 1.PIx 2.Cartão 3.Boleto");
        pagto = entrada.nextInt();
        // processamento
        float subtotal = preco * qtde;
        float subtotslComDesconto;
        if (subtotal >= 100 && subtotal <300) {
            subtotslComDesconto = subtotal - subtotal * 5 / 100;
        }
        else if (subtotal >= 300) {
            subtotslComDesconto = subtotal - subtotal*10/100;

        }
    }

}
