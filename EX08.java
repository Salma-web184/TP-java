import java.util.Scanner;

public class EX08 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();

        if(a+b>c && a+c>b && b+c>a) {
            if(a==b && b==c) {
                System.out.println("Équilatéral");
            } else if(a==b || b==c || a==c) {
                System.out.println("Isocèle");
            } else {
                System.out.println("Scalène");
            }
        } else {
            System.out.println("Triangle invalide");
        }
    }
}
