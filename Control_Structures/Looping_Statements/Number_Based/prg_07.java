import java.util.*;

class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a number:");
        int n = sc.nextInt();

        int count = 0;
        int og = n;

        while (n > 0) {
            count++;
            n = n / 10;
        }

        int temp = og;
        double sum = 0;

        while (temp > 0) {
            int digi = temp % 10;
            sum = sum + Math.pow(digi, count);
            temp = temp / 10;
        }

        if (sum == og)
            System.out.println(og + " is an Armstrong number");
        else
            System.out.println(og + " is not an Armstrong number");

        sc.close();
    }
}
