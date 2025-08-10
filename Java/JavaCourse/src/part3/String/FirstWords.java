package part3.String;

import java.util.Scanner;

public class FirstWords {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        String k;
        System.out.println("Enter a string");
        while(true){
            k = s.nextLine();
            if(k.isEmpty()){
                break;
            }
            String[] p = k.split("\\");
            if(p.length > 0){
                System.out.println(p[0]);
            }
        }
    }
}
