package part2.Methods;

public class Averaging {
    public static void main(String[] args) {
            double result = averaging(2,2,2,2);
        System.out.println(result);
    }
    public static double averaging(int a, int b, int c, int d) {
            return sum(a,b,c,d) / 4.0;

    }
    public static int sum(int a, int b, int c, int d) {
        return a + b + c + d;
    }

}
