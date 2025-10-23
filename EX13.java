import java.util.Scanner;

public class EX13 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Entrer un nombre: ");
        int n = sc.nextInt();
        int count = 0;
        while(n != 1) {
            System.out.print(n + " ");
            if(n % 2 == 0) {
                n /= 2;
            } else {
                n = 3 * n + 1;
            }
            count++;
        }
        System.out.println("1");
        System.out.println("Nombre d'étapes: " + count);
    }
}
