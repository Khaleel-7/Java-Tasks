package part2.recurringproblems;

import java.util.Scanner;

public class ComparingNumbers {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        int k,j;
        System.out.println("Please enter the integer to compare");
        k = s.nextInt();
        System.out.println("Please enter the integer to compare");
        j  = s.nextInt();
        if(k > j){
            System.out.println( k +" Bigger than "+j);
        }else if(k < j){
            System.out.println(k +" Smaller than "+j);
        }else{
            System.out.println(k + " Is Equal To " + j);
        }
    }
}
