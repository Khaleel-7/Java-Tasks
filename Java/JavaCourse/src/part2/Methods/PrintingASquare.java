package part2.Methods;

public class PrintingASquare {
    public static void main(String[] args) {
                printSquare(4);
    }
    public static void printSquare(int size){
        for (int i = 0; i < size; i++) {
            printStars(size);
        }

    }
    public static void printStars(int number){
        for (int i = 0; i < number; i++) {
            System.out.print("*");
        }
        System.out.println();
    }
}
