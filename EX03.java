import java.util.Scanner;

public class EX03 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double c, f;
        System.out.print("Entrez la température en Celsius : ");
        c = sc.nextDouble();
        f = c * 9 / 5 + 32;
        System.out.println("La température en Fahrenheit est : " + f);
        sc.close();
    }
}
