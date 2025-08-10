package part2.MoreLoops;

import java.util.Scanner;

public class CountingToHundred {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        int k;
        System.out.println("Enter the number");
        k = s.nextInt();
        for(int i = k; i <= 100; i++){
            System.out.println(i);
        }
    }
}
