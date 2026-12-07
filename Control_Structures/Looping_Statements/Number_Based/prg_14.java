
import java.util.*;

class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a number:");
        int n = sc.nextInt();

        int og = n;
        int temp = og;
        int sum = 0;

        while (temp > 0) {
            int digi = temp % 10;
            int fact = 1;

            for (int i = 1; i <= digi; i++) {
                fact = fact * i;
            }

            sum = sum + fact;
            temp = temp / 10;
        }

        if (sum == og)
            System.out.println(og + " is a Strong Number");
        else
            System.out.println(og + " is not a Strong Number");

        sc.close();
    }
}
