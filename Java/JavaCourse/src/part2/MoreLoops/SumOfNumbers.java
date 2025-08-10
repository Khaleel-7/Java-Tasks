package part2.MoreLoops;

import java.util.Scanner;

public class SumOfNumbers {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        int k , sum = 0;
        System.out.println("Enter a number: ");
        while(true){
            k = s.nextInt();
            if(k == -1){
                break;
            }
            sum += k;
        }
        System.out.println("Thx! Bye!");
        System.out.println("Sum = " + sum);
    }
}
