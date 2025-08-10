package part2.Methods;

public class AdvancedAstrologyPrintingStarsAndSpaces {
    public static void main(String[] args) {
                printSpaces(3);
                printStars(2);
    }
    public static void printSpaces(int number){
        for (int i = 0; i < number; i++) {
            System.out.print(" ");
        }
    }
    public static void printStars(int number){
        for (int i = 0; i < number; i++) {
            System.out.print("*");
        }
        System.out.println();
    }
}
