package part3.Arrays;

public class PrintNeatly {
    public static void main(String[] args) {
            int arr[] = {1,2,3,4,5};
            printNeatly(arr);
    }
    public static void printNeatly(int [] array){
                for(int i = 0; i < array.length; i++){
                    System.out.print(array[i]);
                    if(i <  array.length - 1){
                        System.out.print(", ");
                    }
                }
            }
}
