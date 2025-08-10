package part2.MoreLoops;

import java.util.Scanner;

public class RepeatingBreakingAndRemembering {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int k;
        System.out.println("Enter a number: ");
        while(true){
            k = in.nextInt();
            if(k == -1){
                break;
            }
        }
        System.out.println("Thx! Bye!");
    }
}
