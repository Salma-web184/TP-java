import java.util.Scanner;

public class EX04 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double m, t, imc;
        System.out.print("Entrez votre masse (kg) : ");
        m = sc.nextDouble();
        System.out.print("Entrez votre taille (m) : ");
        t = sc.nextDouble();
        imc = m / (t * t);
        System.out.printf("Votre IMC est : %.2f\n", imc);
        sc.close();
    }
}
