import java.util.Scanner;

public class EX07 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Entrer votre note: ");
        float note = sc.nextFloat();
        if (note >= 16)
            System.out.print("A");
        else if (note >= 14 && note < 16)
            System.out.print("B");
        else if (note >= 12 && note < 14)
            System.out.print("C");
        else if (note >= 10 && note < 12)
            System.out.print("D");
        else
            System.out.print("F");
    }
}