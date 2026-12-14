import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        /*
         *****
         #####
         *****
         #####
         */
        Scanner sc = new Scanner(System.in);
        System.out.print("unesi broj redova: ");
        int redovi = sc.nextInt();
        System.out.print("unesi broj stupaca: ");
        int stupci = sc.nextInt();

        for (int i = 1; i <= redovi; i = i + 2) {

            for (int j = 1; j <= stupci; j++) {
                System.out.print("*");
            }
            System.out.println();

            for (int k = 1; k <= stupci; k++) {
                System.out.print("#");
            }
            System.out.println();
        }
    }
}