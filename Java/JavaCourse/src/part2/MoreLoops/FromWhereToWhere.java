package part2.MoreLoops;

import java.util.Scanner;

public class FromWhereToWhere {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        int k;
        System.out.println("Enter the number");
        k = s.nextInt();
        for (int i = 0; i <= k; i++) {
            System.out.println(i);
        }
    }
}
