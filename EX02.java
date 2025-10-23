import java.util.Scanner;

public class EX02 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double r, aire;
        System.out.print("Entrez le rayon : ");
        r = sc.nextDouble();
        aire = Math.PI * r * r;
        System.out.println("L'aire du cercle est : " + aire);
        sc.close();
    }
}

