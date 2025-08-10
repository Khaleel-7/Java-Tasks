package part3.Lists;

import java.util.ArrayList;
import java.util.Scanner;

public class ListSize {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        ArrayList<String> list = new ArrayList<>();
        String k;
        while (true) {
            k = s.nextLine();
            if (k.isEmpty()) {
                break;
            }
            list.add(k);
        }
        if (list.size() == 0) {
            System.out.println("List is empty");//In The Output If You Want to See If The List Is Empty Click--> Enter/////
        }else {
            System.out.println("List size is : "+list.size());
        }
    }
}
