package part2.MoreLoops;

import java.util.Scanner;

public class Factorial {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        int k,Factorial = 1;
        System.out.println("Enter the number: ");
        k = s.nextInt();
        for (int i = 1; i <= k; i++) {
            Factorial *= i;
        }
        System.out.println("Factorial = " + Factorial);

    }
}
