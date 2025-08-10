package part2.repeatingfunctionality;

import java.util.Scanner;

public class NumberAndSumOfNumbers {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        int k, sum = 0,count = 0;
        while(true){
            System.out.println("Enter numbers : ");
            k = s.nextInt();
            if(k == 0){
                break;
            }
            sum += k;
            count++;
        }
        System.out.println("Sum of Numbers : "+sum);
        System.out.println("Count : "+count);
    }
}
