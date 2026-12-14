import java.util.Scanner;

public class zadatak_2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int[] godine = new int[7];

        for (int i = 0; i < 7; i++) {
            System.out.print("unesi " + (i + 1) + ". godinu: ");
            godine[i] = sc.nextInt();
        }

        for (int i = 0; i < 7; i++) {
            int g = godine[i];
            if (g % 400 == 0) {
                System.out.println(g + " je prijestupna godina");
            } else if (g % 100 == 0) {
                System.out.println(g + " nije prijestupna godina");
            } else if (g % 4 == 0) {
                System.out.println(g + " je prijestupna godina");
            } else {
                System.out.println(g + " nije prijestupna godina");
            }
        }
    }
}