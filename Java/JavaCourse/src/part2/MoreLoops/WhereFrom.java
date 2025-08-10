package part2.MoreLoops;

import java.util.Scanner;

public class WhereFrom {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        int To,From;
        System.out.println("Where To ");
        To = s.nextInt();
        System.out.println("Where From ");
        From = s.nextInt();
        if (From <= To) {
            for (int i = From; i <= To; i++) {
                System.out.println(i);
            }
        }

    }
}
