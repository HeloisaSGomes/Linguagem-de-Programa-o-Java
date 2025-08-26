import java.util.Scanner;

public class exe3 {
    public static void main(String[] args){

        int a, b, c, d, e;
        Scanner ler = new Scanner(System.in);
        System.out.println("Informe o valor de a: ");
        a = ler.nextInt();
        System.out.println("Informe o valor de b: ");
        b = ler.nextInt();
        System.out.println("Informe o valor de c: ");
        c = ler.nextInt();
        System.out.println("Informe o valor de d: ");
        d = ler.nextInt();
        System.out.println("Informe o valor de e: ");
        e = ler.nextInt();

        int aux;

        for (int i = 1; i <=4 ; i++){
            if(a>b) {
                aux = a;
                a = b;
                b = aux;
            }
            if(b>c) {
                aux = b;
                b = c;
                c = aux;
            }
            if(c>d) {
                aux = c;
                c = d;
                d = aux;
            }
            if(d>e) {
                aux = d;
                d = e;
                e = aux;
            }

            }
        System.out.println( " Após a troca ficou assim: " + a +" " + b + " " + c + " " + d + " " + e );
        }
    }
