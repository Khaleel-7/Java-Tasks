package part3.String;

import java.util.Scanner;

public class PersonalDetails {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        String longestName = "";
        int sumYears = 0;
        int count = 0;

        while (true) {
            String input = s.nextLine();
            if (input.isEmpty()) {
                break;
            }

            String[] parts = input.split(",");
            String name = parts[0].trim();
            int birthYear = Integer.parseInt(parts[1].trim());

            if (name.length() > longestName.length()) {
                longestName = name;
            }

            sumYears += birthYear;
            count++;
        }

        double averageYear = (double) sumYears / count;

        System.out.println("Longest name: " + longestName);
        System.out.println("Average of the birth years: " + averageYear);
    }
}
