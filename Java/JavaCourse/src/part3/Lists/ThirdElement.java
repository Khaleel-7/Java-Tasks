package part3.Lists;

import java.util.ArrayList;
import java.util.Scanner;

public class ThirdElement {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        ArrayList<String> list = new ArrayList<>();
        String a;
        System.out.println("Enter A String : ");
        while (true) {
            a = s.nextLine();
            if(a.isEmpty()){
                break;
            }
            list.add(a);
        }
        System.out.println(list.get(2));
    }
}
