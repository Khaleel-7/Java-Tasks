package part2.Methods;

import java.util.Scanner;

public class FromOneToParameter {
    public static void main(String[] args) {
        printUntilNumber(2);

    }
    public static void printUntilNumber(int number) {
        for (int i = 0; i < number; i++) {
            System.out.println(i);
        }

    }
}
