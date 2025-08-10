package part3.Lists;

import java.util.ArrayList;
import java.util.Scanner;

public class IndexOfSmallest {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        ArrayList<Integer> list = new ArrayList<>();
        int k;
        while (true) {
            k  = s.nextInt();
            if (k == 9999) {
                break;
            }
            list.add(k);
        }
        int smallest = list.get(0);
        for(int l : list){
            if(smallest > l){
                smallest = l;
            }
        }
        System.out.println("Smallest In List : " + smallest);

        for (int i = 0; i < list.size(); i++) {
            if(list.get(i) == smallest){
                System.out.println("Found At Index " + i);
            }
        }


    }
}
