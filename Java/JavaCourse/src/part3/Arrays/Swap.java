package part3.Arrays;

import java.util.Scanner;

public class Swap {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        int k;
        int arr[]={1,3,5,7,9};
        for(int a : arr){
            System.out.println(a);
        }
        int index1,index2;
        System.out.println("Please enter the 1st Index :");
        index1 = s.nextInt();
        System.out.println("Please enter the 2nd Index :");
        index2 = s.nextInt();

        int temp = arr[index1];
        arr[index1] = arr[index2];
        arr[index2] = temp;

        System.out.println();
        for(int a : arr){
            System.out.println(a);
        }
    }
}
