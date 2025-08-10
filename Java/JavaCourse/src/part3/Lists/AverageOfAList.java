package part3.Lists;

import java.util.ArrayList;
import java.util.Scanner;

public class AverageOfAList {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        ArrayList<Integer> list = new ArrayList<>();
        int k;
        while (true) {
            k = s.nextInt();
            if(k == -1){
                break;
            }
            list.add(k);
        }
        int sum = 0 ,count = 0;
        float avg = 0;
        for(int l : list){
            sum += l;
            count++;
            avg = (float) sum / list.size();
        }
        System.out.println("Sum "+sum);
        System.out.println("Count "+count);
        System.out.println("Average is " + avg);
    }
}
