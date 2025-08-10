package part2.repeatingfunctionality;

import java.util.Scanner;

public class OnlyPositives {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        int k;
        while (true) {
            System.out.println("Give A Number: ");
            k = s.nextInt();
            if(k < 0) {
                System.out.println("Unsuitable number");
                continue;
            }
            if(k == 0){
                break;
            }
            if(k > 0){
                System.out.println(k*k);
            }
        }
    }
}

