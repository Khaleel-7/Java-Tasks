package part2.repeatingfunctionality;

import java.util.Scanner;

public class AreWeThereYet {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        int k;
        while(true){
            System.out.println("Enter Any Number??????");
            k = s.nextInt();
            if(k == 4){
                break;
            }
        }
        System.out.println("Thanks!!!!!!");


    }
}
