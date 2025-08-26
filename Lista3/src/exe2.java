import java.util.Scanner;

public class exe2 {
    public static void main(String[] args){

    Scanner entrada = new Scanner(System.in);
    System.out.println("informe o valor da compra");
    double valor = entrada.nextDouble();
    double soma = 0;
    float qtde = 0;
            while(valor > 0)

    {
        soma = soma + valor;
        qtde++;
        System.out.println("Digite o valor da compra do cliente( Caso seja o final digite um número negativo)");
        valor = entrada.nextDouble();
    }
            double media = 0;
            if (qtde != 0){
                media = soma/ qtde;
    }
            System.out.println("Qtde de clientes" + qtde + "Média das compras" + media);
}
}