package part2.repeatingfunctionality;

import java.util.Scanner;

public class NumberOfNegativeNumbers {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        int k;
        int count = 0;
        while(true){
            System.out.println("Enter a number : ");
            k = s.nextInt();
            if(k < 0){
            }
            if(k == 0){
                break;
            }
            count++;
        }
        System.out.println("Number Of Neg Num : "+count);

    }
}
