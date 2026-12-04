
import java.util.*;
class Main {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter 3 digit number:");
        int N=sc.nextInt();
        int a=N/10;
        int b=a%10;
        System.out.println("Middle digit of a 3-digit number:"+b);
    }
}
