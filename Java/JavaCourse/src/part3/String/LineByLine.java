package part3.String;

import java.util.Scanner;

public class LineByLine {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        String k;
        System.out.println("Please enter a String: ");
        while(true){
            k = s.nextLine();
            if(k.isEmpty()){
                break;
            }
            String[]parts =  k.split(" ");
            for(String p : parts){
                System.out.println(p);
            }
        }

    }
}
