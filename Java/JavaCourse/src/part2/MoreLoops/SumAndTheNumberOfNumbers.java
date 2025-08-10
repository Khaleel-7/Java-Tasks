package part2.MoreLoops;

import java.util.Scanner;

public class SumAndTheNumberOfNumbers {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        int k, sum = 0 ,count = 0;
        System.out.println("Enter the number: ");
        while(true){
            k = s.nextInt();
            if(k == -1){
                break;
            }
            sum += k;
            count++;
        }
        System.out.println("Thx! Bye!");
        System.out.println("Sum = " + sum);
        System.out.println("Count = " + count);

    }
}
