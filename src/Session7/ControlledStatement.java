package Session7;

import java.util.Scanner;

public class ControlledStatement {
    // if-else conditions-
    public static void main (String[] args){
    // print Even and Odd
        Scanner input = new Scanner(System.in);

        int num = input.nextInt();
        if (num % 3 == 0)
        {
            System.out.println(" The number is an Even number");
        }
        else
            System.out.println(" The number is an Odd number");

    }
}

// Q. Print leap year with if else.
