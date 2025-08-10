package part3.Lists;

import java.util.ArrayList;
import java.util.Scanner;

public class LastInList {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        ArrayList<String> list = new ArrayList<>();
        String k;
        while (true) {
            k = s.nextLine();
            if(k.isEmpty()) {
                System.out.println("List is empty");
                break;

            }
            list.add(k);
        }
        if(list.size() > 0){
            System.out.println("List is : "+list.get(list.size()-1));
        }
    }
}
