package part3.Arrays;

import java.util.Scanner;

public class IndexWasNotFound {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
       // int k;
        int arr[] = {1,2,3,4,5};
        for(int a : arr){
            System.out.println(a);
        }
        int search;
        boolean found = false;
        System.out.println("Search For : ");
        search = s.nextInt();
        for(int i = 0; i < arr.length; i++){
            if(arr[i] == search){
                System.out.println(search + " Found At Index " + i);
                found = true;
                break;
            }
        }
        if(!found){
            System.out.println(search + " Not Found");
        }
    }
}
