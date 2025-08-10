package part2.recurringproblems;

import java.util.Scanner;

public class AbsoluteValue {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        int k;
        System.out.println("Enter An Integer : ");
        k = s.nextInt();
        if(k < 0){
            System.out.println(k * -1);
        }else{
            System.out.println("the given integer Is : . "+k);
        }
    }
}
