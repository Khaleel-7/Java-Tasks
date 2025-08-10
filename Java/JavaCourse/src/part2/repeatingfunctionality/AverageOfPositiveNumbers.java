package part2.repeatingfunctionality;

import java.util.Scanner;

public class AverageOfPositiveNumbers {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        int k,sum = 0,count = 0;
        double avg = 0;
        while(true){
            System.out.println("Enter Number : ");
            k = s.nextInt();
            if(k > 0){

            }
            if(k == 0){
                break;
            }
            sum += k;
            count++;
            avg = sum / count;
        }
        System.out.println("Sum of Numbers : "+sum);
        System.out.println("Count : "+count);
        System.out.println("Avg Of Positive Numbers : "+avg);
    }
}
