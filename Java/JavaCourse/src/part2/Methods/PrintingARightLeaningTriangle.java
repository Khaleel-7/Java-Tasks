package part2.Methods;

public class PrintingARightLeaningTriangle {
    public static void main(String[] args) {
            printTriangle(4);

    }
    public static void printTriangle(int size){
        for (int i = 0; i <= size; i++) {
            printSpaces(size - i);
            printStars(size -i);
        }
    }
    public static void printStars(int number){
        for (int i = 0; i < number; i++) {
            System.out.print("*");
        }
        System.out.println();
    }
    public static void printSpaces(int number){
        for (int i = 0; i < number; i++) {
            System.out.print(" ");
        }
    }
}
