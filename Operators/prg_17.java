
import java.util.*;
class Main {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a:");
        int a=sc.nextInt();
        System.out.println(((a>0)&&(a&(a-1))==0?"a is power of 2":"a is not a power of 2"));
    }
}
