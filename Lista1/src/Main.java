import java.util.Scanner;

// todo progrma Java começa definindo uma classe
public class Main {
    // definição da função main, executada quando o programa roda
    public static void main(String[] args) {
        // comando de saída -  a função printl pertence a classe System
        System.out.println("Hello world!");
        System.out.println("Bom dia!");

        // Java é fortemente tipado (float. char, int, double, boolean)
        // declara variável e atribui valor a ela
        char letra = 'A';
        float nota = 6.5f;
        int idade = 19;
        boolean resposta = true;
        String nome = "Murilo";
        //exibe os dados das variáveis para o usuário
        System.out.println("Letra: " + letra + "\nNota " + nota + "\nIdade: " + idade + "\nResposta: " + resposta + "\nNome: " + nome);

        //comando de entrada
        //utilização de classe Scanner
        Scanner entrada = new Scanner(System.in);
        System.out.println("Digite uma nota: ");
        float nota1 = entrada.nextFloat();
        System.out.println("Digite outra nota: ");
        float nota2 = entrada.nextFloat();
        System.out.println("Digite o nome do aluno: ");
        String nomeAluno = entrada.next();
        // calcule a soma das notas
        float soma = nota1 + nota2;
        float media = soma/ 2;
        System.out.println(" A média do aluno " + nomeAluno + " é " + media);


        Scanner entrada = new Scanner(System.in);
        System.out.println(" Entre com o nome do funcionário ");
        String nome = entrada.next();
        System.out.println("Quantidade de horas trabalhadas");
        float horas = entrada.nextFloat();
        System.out.println(" O valor da hora trabalhada");
        float valor = entrada.nextFloat();
        System.out.println("Seu salario é");
        float valor = horas * valor;



    }
}