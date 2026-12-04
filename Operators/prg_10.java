
import java.util.*;
class Main {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter 3 digit number:");
        int N=sc.nextInt();
        int first_digit=N/100;
        int last_digit=N%10;
        System.out.println("Sum of the first and last digit of a 3-digit number:"+(first_digit+last_digit));
    }
}
