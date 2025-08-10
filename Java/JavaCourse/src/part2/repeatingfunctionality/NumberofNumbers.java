package part2.repeatingfunctionality;

import java.util.Scanner;

public class NumberofNumbers {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        int k;
        int Count = 0;
        while(true){
            System.out.println("Enter a number : ");
            k = s.nextInt();
            if(k == 0){
                break;
            }
            Count++;
        }
        System.out.println("Number Of Numbers Are : "+Count);
    }
}
