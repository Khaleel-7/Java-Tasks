package part3.Lists;

import java.util.ArrayList;
import java.util.Scanner;

public class IndexOf {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        ArrayList<Integer> list = new ArrayList<Integer>();
        int k;
        while (true) {
            k  = s.nextInt();
            if(k == -1){
                break;
            }
            list.add(k);
        }
        int index = 0;
        System.out.println("Index For : ");
        index = s.nextInt();
        for (int i = 0; i < list.size(); i++) {
            if(list.get(i) == index){
                System.out.println(index + " is At Index " + i);
            }
        }
    }
}
