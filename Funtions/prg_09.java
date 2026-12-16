
import java.util.*;
public class Main {
    static int Sum(int n) {
        if(n==0)
            return 0;
        return (n%10)+Sum(n/10);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number to find sum of digits:");
        int n=sc.nextInt();
        System.out.println(Sum(n));
    }
}
