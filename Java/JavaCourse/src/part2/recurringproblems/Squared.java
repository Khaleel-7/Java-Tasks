package part2.recurringproblems;

import java.util.Scanner;

public class Squared {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        int k = 0;
        System.out.println("Enter An Integer number");
        k = s.nextInt();
        int sqr = k * k;
        System.out.println("The square root of " + k + " is " + sqr);


    }
}
