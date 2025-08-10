package part3.Lists;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class IndexOfGreatest {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        ArrayList<Integer> list = new ArrayList<Integer>();
        int k;
        while (true) {
            k = s.nextInt();
            if (k == -1) {
                break;
            }
            list.add(k);
        }
        int greatest = list.get(0);
        for(int l : list){
            if(greatest < l){
                greatest = l;
            }
        }
        System.out.println("Greatest In List : " + greatest);

        for (int i = 0; i < list.size(); i++) {
            if(list.get(i) == greatest){
                System.out.println("Found At Index " + i);
            }
        }
    }
}
