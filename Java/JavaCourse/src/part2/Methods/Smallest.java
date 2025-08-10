package part2.Methods;

public class Smallest {
    public static void main(String[] args) {
        Smallest(2,5); // Case1
        Smallest(5,2); // Case2
    }
    public static void Smallest(int a, int b) {
        if(a < b){
            System.out.println(a + " Is Smallest");
        }else{
            System.out.println(a + " Is Biggest");
        }
    }
}
