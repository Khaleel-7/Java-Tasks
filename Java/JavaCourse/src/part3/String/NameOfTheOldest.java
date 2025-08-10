package part3.String;

import java.util.Scanner;

public class NameOfTheOldest {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);

        String oldestName = "";
        int oldestAge = 0;

        while (true) {
            String input = s.nextLine();
            if (input.isEmpty()) {
                break;
            }

            String[] parts = input.split(",");
            String name = parts[0].trim();
            int age = Integer.parseInt(parts[1].trim());

            if (age > oldestAge) {
                oldestAge = age;
                oldestName = name;
            }
        }

        System.out.println("Name of the oldest: " + oldestName);
    }
}
