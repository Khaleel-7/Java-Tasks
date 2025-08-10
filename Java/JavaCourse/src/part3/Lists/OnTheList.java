package part3.Lists;

import java.util.ArrayList;
import java.util.Scanner;
public class OnTheList {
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
            String search;
            System.out.println("Search For :");
            search = s.nextLine();
            if(list.contains(search)){
                System.out.println(search +" Was Found : ");
            }else{
                System.out.println(search +" Was Not Found : ");
            }
    }
}
