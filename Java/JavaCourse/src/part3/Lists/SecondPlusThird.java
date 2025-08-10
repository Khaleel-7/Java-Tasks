package part3.Lists;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class SecondPlusThird {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        List<Integer> list = new ArrayList<>();
        int k;
        while(true) {
            k = in.nextInt();
            if (k == 0) {
                break;
            }
            list.add(k);
        }
        int sum = list.get(1) + list.get(2);
        System.out.println("The Sum IS : "+sum);

    }
}
