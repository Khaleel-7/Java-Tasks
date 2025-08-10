package part2.Methods;

public class PrintingAChristmasTree {
    public static void main(String[] args) {
            christmasTree(10);
    }
    public static void christmasTree(int height){
        for (int i = 0; i <= height; i++) {
            printSpaces(height - i);
            printStars(2 * i - 1);
        }
        for (int i = 0; i < 2; i++) {
            printSpaces(height - 2);
            printStars(3);
        }
    }
    public static void printStars(int number){
        for (int i = 0; i < number; i++) {
            System.out.print("*");
        }
        System.out.println();
    }
    public static void printSpaces(int size){
        for (int i = 0; i <= size; i++) {
            System.out.print(" ");
        }
    }
}
