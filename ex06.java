import java.util.Locale;
import java.util.Scanner;
public class ex06 {
    public static void main(String[] args) {
    Locale.setDefault(Locale.US);
    Scanner sc = new Scanner(System.in);

    int numero = sc.nextInt();
    int numero2 = sc.nextInt();
     if (numero % numero2 == 0 || numero2 % numero == 0) {
        System.out.println("Sao Multiplos");
    }
    else if (numero2 % numero != 0 || numero % numero2 != 0) {
        System.out.println("Nao sao Multiplos");
    }
    sc.close();
    }
}
