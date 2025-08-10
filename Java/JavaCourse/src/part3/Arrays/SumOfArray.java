package part3.Arrays;

import java.util.Scanner;

public class SumOfArray {
    public static void main(String[] args) {
        int arr[] = {1,2,3,4,5};
        System.out.println("The Sum Is : "+sumOfNumberInArray(arr));
    }
    public static int sumOfNumberInArray(int[] arr) {
        int sum = 0;
        for (int i = 0; i < arr.length; i++) {
            sum += arr[i];
        }
        return sum;
    }
}
