package part3.String;

import java.util.Scanner;

public class AVClub {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        String k;
        System.out.println("Please enter A String : ");
        while(true){
            k = s.nextLine();
            if(k.isEmpty()){
                break;
            }
            String[] parts =  k.split(" ");

            for(String p : parts){
                if(p.contains("av")){
                    System.out.println(p);
                }
            }
        }
    }
}
