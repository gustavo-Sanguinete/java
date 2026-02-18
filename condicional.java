import java.util.Scanner;
public class condicional {
    public static void main (String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Digite um numero inteiro:");
        int numero = sc.nextInt();
        if (numero < 0) {
            System.out.println("negativo");
        }
        else if (numero == 0) {
            System.out.println("zero");
        }
        else {
            System.out.println("positivo");
        }

        if (numero % 2 == 0) {
            System.out.println("par");
        }
        else {
            System.out.println("impar");
        }
        sc.close();
    }
}