import java.util.*;
class Main {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a character:");
        char a=sc.next().charAt(0);
        int n=(int)a;
        System.out.println("ASCII Value of the character is:"+n);
        if(n==0)
             System.out.println("Zero");
        else if(n%2==0)
             System.out.println("ASCII value is even");  
        else
            System.out.println("ASCII value is odd");
    }
}
