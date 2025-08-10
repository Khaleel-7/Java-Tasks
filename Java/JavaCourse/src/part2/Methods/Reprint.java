package part2.Methods;

import java.util.Scanner;

public class Reprint {
    public static void printText() {
        System.out.println("In a hole in the ground there lived a method\n");
    }

    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        int k;
        System.out.println("How Many Times : ");
        k = s.nextInt();
        for (int i = 0; i <k ; i++) {
         printText();
        }

    }
}
