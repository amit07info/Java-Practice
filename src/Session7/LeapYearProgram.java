package Session7;

import java.util.Scanner;

public class LeapYearProgram {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        System.out.print("Enter a year: ");

        int year = input.nextInt();

        // Leap year logic
        if (year % 10 == 0) {
            System.out.println(year + " is a Leap Year");
        }
        else {
            System.out.println(year + " is NOT a Leap Year");
        }

    }
}