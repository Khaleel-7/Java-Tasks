package part2.recurringproblems;

import java.util.Scanner;

public class MultiplytwoAdditionOperation {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        int k , j;
        System.out.println("Enter the first number");
        k = s.nextInt();
        System.out.println("Enter the second number");
        j = s.nextInt();
        int sum =  k + j;
        int srq = sum * sum;
        System.out.println(sum);
        System.out.println(srq);
    }
}
