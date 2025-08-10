package part3.Lists;

import java.util.ArrayList;
import java.util.Scanner;

public class GreatestInList {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        ArrayList<Integer> list = new ArrayList<>();
        int k;
        while(true) {
            k = s.nextInt();
            if(k == -1){
                break;
            }
            list.add(k);
        }
        int greatest = list.get(0);

        for (int l : list) {
            if(l > greatest) {
                greatest = l;
            }
        }
        System.out.println("Greatest In List : " + greatest);
    }
}
