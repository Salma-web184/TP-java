import java.util.Scanner;

public class EX11 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
         System.out.println("Enter un nombre:");
        int n = sc.nextInt();
        
        int somme1= 0;
        for(int i = 1; i <= n; i++) {
            somme1 += i;
        }
        System.out.println("Somme avec for: " + somme1);
        
        int somme2 = 0;
        int i = 1;
        while(i <= n) {
            somme2 += i;
            i++;
        }
        System.out.println("Somme avec while: " + somme2);
    }
}
