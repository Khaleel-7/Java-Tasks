package part2.MoreLoops;

import java.util.Scanner;

public class SumOfASequenceTheSequel {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        int k,j,sum = 0;
        System.out.println("Enter The 1st Number :  ");
        k = s.nextInt();
        System.out.println("Enter The 2nd Number :  ");
        j = s.nextInt();
        for (int i = k; i <= j; i++) {
            sum += i;
        }
        System.out.println("Sum = " + sum);
    }
}
