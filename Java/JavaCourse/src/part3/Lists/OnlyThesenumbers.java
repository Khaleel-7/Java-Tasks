package part3.Lists;

import java.util.ArrayList;
import java.util.Scanner;

public class OnlyThesenumbers {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        ArrayList<Integer> list = new ArrayList<>();
        int k,from,to;
        while(true) {
            k = s.nextInt();
            if(k == -1) {
                break;
            }
            list.add(k);
        }
        System.out.println("Where From : ");
        from = s.nextInt();
        System.out.println("Where to :");
        to = s.nextInt();

            for (int i = from; i <= to; i++) {
                System.out.println(list.get(i));
            }


    }
}
