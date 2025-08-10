package part2.Methods;

public class Greatest {
    public static void main(String[] args) {
        System.out.println(Greatest(10,20,30));
    }
    public static int Greatest(int a, int b, int c) {
        int max = a; // 10 20 30
        if(max < b)
            max = b;
        if(max < c)
            max = c;
        return max;
    }
}
