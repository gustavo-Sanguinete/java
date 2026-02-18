import java.util.Locale;
import java.util.Scanner;
public class ex04 {
    public static void main(String[] args) {
     Locale.setDefault(Locale.US);
     Scanner sc = new Scanner(System.in);
     
     int  number = sc.nextInt();
     int  hours = sc.nextInt();
       Double valperhour = sc.nextDouble();
        Double salary = hours * valperhour;
        System.out.println("NUMBER = " + number);
        System.out.printf("SALARY = %.2f%n", salary);
        sc.close();
    }
}
