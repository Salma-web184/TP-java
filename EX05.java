import java.util.Scanner;

public class EX05 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Entrer un nombre : ");
        int nbr = sc.nextInt();
        if (nbr % 2 == 0)
            System.out.print(nbr + " est pair");
        else
            System.out.print(nbr + " est impair");
    }
}