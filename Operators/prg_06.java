
import java.util.*;
class Main {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a:");
        int a=sc.nextInt();
        System.out.println("Enter b:");
        int b=sc.nextInt();
        int temp=a;
        a=b;
        b=temp;
        System.out.println("After Swapping two numbers using a third variable\n a="+a+"\n b="+b);
    }
}
