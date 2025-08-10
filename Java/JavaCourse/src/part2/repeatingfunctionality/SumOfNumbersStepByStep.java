package part2.repeatingfunctionality;

import java.util.Scanner;

public class SumOfNumbersStepByStep {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        int k;
        int sum = 0;
        while(true){
            System.out.println("Enter a number : ");
            k = s.nextInt();
            sum = sum + k;
            System.out.println("Sum of Numbers : "+sum);
        }



    }
}
