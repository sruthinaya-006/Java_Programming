import java.util.*;
class Main {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a 3-digit Number:");
        int n=sc.nextInt();
        int a=n/100;
        System.out.printf("The first digit is:%d\n",a);
        if(a%2==0)
            System.out.println("\nThe first digit is even"); 
        else 
            System.out.println("The first digit is odd");
    }
}
