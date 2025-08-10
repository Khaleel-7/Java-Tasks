package part3.Arrays;

public class PrintInStars {
    public static void main(String[] args) {
            int arr[] = {1,2,3,4,5};
            printArrayInStars(arr);
    }
    public static void printArrayInStars(int[] array){
        for(int a : array){
            for (int i = 0; i < a; i++) {
                System.out.print("*");
            }
            System.out.println(" ");
        }
    }
}
