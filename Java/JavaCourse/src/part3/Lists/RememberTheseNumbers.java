package part3.Lists;

import java.util.ArrayList;
import java.util.Scanner;

public class RememberTheseNumbers {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        ArrayList<Integer> list = new ArrayList<>();
        int k;
        System.out.println("Enter List");
        while(true) {
            k = s.nextInt();
            if(k == -1){
                break;
            }
            list.add(k);
        }
        for(int l : list) {
            System.out.println(l);
        }
    }
}
