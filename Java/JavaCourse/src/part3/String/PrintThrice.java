package part3.String;

import java.util.Scanner;

public class PrintThrice {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        String k;
        System.out.println("Please Enter A String :");
        k  = s.nextLine();
        for (int i = 0; i < 3; i++) {
            System.out.print(k + " ");
        }
    }
}
