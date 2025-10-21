import java.util.Random;
import java.util.Scanner;

public class Ass_02_Craps {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        Random r = new Random();

        String again = "y";
        while (again.equalsIgnoreCase("y")) {
            int d1 = r.nextInt(6) + 1;
            int d2 = r.nextInt(6) + 1;
            int sum = d1 + d2;

            System.out.println("Die 1: " + d1 + "  Die 2: " + d2 + "  Sum: " + sum);

            if (sum == 2 || sum == 3 || sum == 12) {
                System.out.println("Crapped out. You lose.");
            } else if (sum == 7 || sum == 11) {
                System.out.println("Natural! You win.");
            } else {
                int point = sum;
                System.out.println("Point is " + point);
                int s = 0;
                while (s != point && s != 7) {
                    System.out.println("Trying for point");
                    d1 = r.nextInt(6) + 1;
                    d2 = r.nextInt(6) + 1;
                    s = d1 + d2;
                    System.out.println("Die 1: " + d1 + "  Die 2: " + d2 + "  Sum: " + s);
                }
                if (s == point) {
                    System.out.println("Made point and won.");
                } else {
                    System.out.println("Got a seven and lost.");
                }
            }

            System.out.print("Play again? (y/n): ");
            again = in.nextLine();
        }

        System.out.println("Bye");
        in.close();
    }
}