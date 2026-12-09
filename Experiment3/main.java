import java.util.*;

class Main {
    static int count = 0;

    static int fib(int n) {
        count++;
        if (n <= 1) return n;
        return fib(n - 1) + fib(n - 2);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Name: G.Thulasi");
        System.out.println("Register Number: 2117250020485");

        System.out.print("Enter number of terms: ");
        int n = sc.nextInt();

        if (n <= 0) {
            System.out.println("Invalid input");
            return;
        }

        System.out.println("Fibonacci Sequence:");
        for (int i = 0; i < n; i++)
            System.out.print(fib(i) + " ");

        System.out.println("\nFunction Calls: " + count);
    }
}
