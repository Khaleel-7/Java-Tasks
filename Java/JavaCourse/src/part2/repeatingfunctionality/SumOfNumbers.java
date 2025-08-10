package part2.repeatingfunctionality;

import java.util.Scanner;

public class SumOfNumbers {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        int k;
        int sum = 0;
        while(true){
            System.out.println("Enter Number  : ");
            k = s.nextInt();
            if(k == 0){
                break;
            }
            sum += k;
        }
        System.out.println("Sum of Numbers : "+sum);
    }
}
