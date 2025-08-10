package part3.String;

import java.util.Scanner;

public class IsItTrue {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        String k;
        System.out.println("Please Give A String : ");
        k = s.nextLine();
        if(k.equalsIgnoreCase("true")){ //الغرض منها: مقارنة النصوص بدون ما نهتم إذا الحروف كبيرة أو صغيرة (Case Insensitive).
            System.out.println("You Got It Right !!!!!!");
        }else{
            System.out.println("Try Again !!!!!!");
        }
    }
}
