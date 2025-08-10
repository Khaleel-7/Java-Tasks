package part3.Lists;

import java.util.ArrayList;
import java.util.Scanner;

public class FirstAndList {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        ArrayList<String> list = new ArrayList<>();
        String k;
        System.out.println("Enter List");
        while(true) {
            k = s.nextLine();
            if(k.isEmpty()) {
                break;
            }
            list.add(k);
        }
        System.out.println(list.get(0));
        System.out.println(list.get(list.size()-1));
    }
}
