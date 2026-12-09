import java.util.Scanner;

public class THREE {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int sum = 0;

        for(int i = 0; i <= n; i++) {
            sum = sum + i;
        }

        System.out.println("sum from 1 to "+n+" is:" + sum);
        System.out.println("NAME : THULASI G");
        System.out.println("REG NO : 2117250020485");
    }
}
