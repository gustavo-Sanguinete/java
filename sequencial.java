import java.util.Locale;
import java.util.Scanner;
public class sequencial {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        int v1 = sc.nextInt();
        int v2 = sc.nextInt();
        int soma = v1 + v2;
        System.out.println("soma = " + soma);
        sc.close();
    }
}