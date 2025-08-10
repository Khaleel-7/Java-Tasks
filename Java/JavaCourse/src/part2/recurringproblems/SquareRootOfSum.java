package part2.recurringproblems;

import java.util.Scanner;

public class SquareRootOfSum {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        int k,j;
        System.out.println("Enter the 1st number");
        k = s.nextInt();
        System.out.println("Enter the 2nd number");
        j = s.nextInt();
        int sum = k + j;
        double sqr = Math.sqrt(sum);
        System.out.println("The square root of " + sum + " is " + sqr);
    }
}
