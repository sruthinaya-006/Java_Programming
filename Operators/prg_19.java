
import java.util.*;
class Main {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a:");
        int a=sc.nextInt();
        System.out.println("Enter b:");
        int b=sc.nextInt();
        System.out.println("Enter c:");
        int c=sc.nextInt();
        System.out.println((a>b&&a>c)?"a is greater than b and c":(b>c)?"b is greater than a and c":"c is greater than a and b");
    }
}
