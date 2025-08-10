package part2.MoreLoops;

import java.util.Scanner;

public class SumOfASequence {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        int k , sum = 0;
        System.out.println("Last Number");
        k = s.nextInt();
        for (int i = 0; i <= k; i++){
            sum += i;
        }
        System.out.println("Sum = " + sum);

    }
}
