package part3.Lists;

import java.util.ArrayList;
import java.util.Scanner;

public class OnTheList2 {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        ArrayList<String> list = new ArrayList<>();
        String k;
        while (true) {
            k = s.nextLine();
            if(k.isEmpty()) {
                break;
            }
            list.add(k);
        }
        String search;
        System.out.println("Search For :");
        search = s.nextLine();
        if (list.contains(search)) {
            System.out.println(search + " was found!");
        } else {
            System.out.println(search + " was not found!");
        }
        for (int i = 0; i < list.size(); i++) {
            if(list.get(i).equals(search)) {
                System.out.println("Found At Index " +i);
            }
        }
    }
}
