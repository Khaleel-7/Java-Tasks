package part2.repeatingfunctionality;

import java.util.Scanner;

public class CarryOn {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        String k;
        while(true){
            System.out.println("Shall We Carry On????");
            k  = s.nextLine();
            if(k.equals("No")){
                break;
            }
        }
    }
}
