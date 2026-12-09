import java.util.Scanner;
import java.util.InputMismatchException;

public class demo {

    static boolean isPrime(int n) {
        if (n <= 1) {
            return false;
        }

        for (int i = 2; i <= Math.sqrt(n); i++) {
            if (n % i == 0) {
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        String input = sc.nextLine().trim();

        try {
            // Range input: two numbers
            String[] values = input.split("\\s+");

            if (values.length == 2) {
                int start = Integer.parseInt(values[0]);
                int end = Integer.parseInt(values[1]);

                if (start > end) {
                    int temp = start;
                    start = end;
                    end = temp;
                }

                System.out.print("Prime numbers between " + start + " and " + end + ": ");
                boolean found = false;

                for (int i = Math.max(2, start); i <= end; i++) {
                    if (isPrime(i)) {
                        System.out.print(i + " ");
                        found = true;
                    }
                }

                if (!found) {
                    System.out.print("No prime numbers");
                }
            }

            // Single number
            else if (values.length == 1) {
                int n = Integer.parseInt(values[0]);

                if (isPrime(n)) {
                    System.out.println(n + " is Prime");
                } else {
                    System.out.println(n + " is Not Prime");
                }
            }

            // Invalid input
            else {
                System.out.println("Invalid input! Please enter a valid integer.");
            }

        } catch (NumberFormatException e) {
            System.out.println("Invalid input! Please enter a valid integer.");
        }

        sc.close();
        System.out.println(" ");
        System.out.println(" - - - - - - - - - - - - ");
        System.out.println("Name:THULASI G");
        System.out.println("Reg.No:2117250020485");
        System.out.println("------------");
    }
}
