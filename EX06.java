import java.util.Scanner;

public class EX06 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter le premier nombre: ");
        float a = sc.nextFloat();
        System.out.print("Enter le deuxieme nombre: ");
        float b = sc.nextFloat();
        System.out.print("Enter le troisieme nombre: ");
        float c = sc.nextFloat();
        if (a > b && a > c)
            System.out.print("Le plus grand nombre est : " + a);
        else if (b > a && b > c)
            System.out.print("Le plus grand nombre est : " + b);
        else
            System.out.print("Le plus grand nombre est : " + c);
    }
}