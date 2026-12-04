
import java.util.*;
class Main {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a:");
        int a=sc.nextInt();
        System.out.println((a>0)?"a is positive":(a<0)?"a is negative":"a is zero");
    }
}
