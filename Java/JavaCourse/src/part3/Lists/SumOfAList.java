package part3.Lists;

import java.util.ArrayList;
import java.util.Scanner;

public class SumOfAList {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        ArrayList<Integer> list = new ArrayList<>();
        int k;
        while(true){
            k = s.nextInt();
            if(k == -1){
                break;
            }
            list.add(k);
        }
        int sum = 0;

        for(int l : list){
            sum += l;
        }
        System.out.println("The Sum Is : "+sum);
        }
    }

