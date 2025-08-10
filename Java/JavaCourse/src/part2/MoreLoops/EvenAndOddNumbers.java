package part2.MoreLoops;

import com.sun.source.tree.InstanceOfTree;

import java.util.Scanner;

public class EvenAndOddNumbers {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        int k ,sum = 0, count = 0;
        double  avg = 0;
        int even = 0, odd = 0;
        System.out.println("Enter the number: ");
        while(true){
            k = s.nextInt();
            if(k % 2 == 0){
                even++;
            }else{
                odd++;
            }
            if(k == -1){
                break;
            }

            sum = sum + k;
            count++;
            avg = sum / count;
        }
        System.out.println("Thx! Bye!");
        System.out.println("Sum = " + sum);
        System.out.println("Count = " + count);
        System.out.println("Avg = " + avg);
        System.out.println("Even = " + even);
        System.out.println("Odd = " + odd);


    }
}
