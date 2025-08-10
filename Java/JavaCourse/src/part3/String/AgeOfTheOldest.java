package part3.String;

import java.util.Scanner;

public class AgeOfTheOldest {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int oldestAge = 0;

        while (true) {
            String line = scanner.nextLine();
            if (line.isEmpty()) {
                break;
            }

            String[] parts = line.split(",");
            String name = parts[0];
            int age = Integer.parseInt(parts[1].trim()); // نحول العمر إلى عدد صحيح

            if (age > oldestAge) {
                oldestAge = age;
            }
        }

        System.out.println("Age of the oldest: " + oldestAge);
    }
}
