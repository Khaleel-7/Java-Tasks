package part2.MoreLoops;

import java.util.Scanner;

public class Counting {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        int num;
        System.out.println("Enter Number : ");
        num = s.nextInt();
        for(int i = 0; i <= num; i++){
            System.out.println(i);
        }
    }
}
