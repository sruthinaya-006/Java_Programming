import java.util.*;
class Main {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a Number 1:");
        int n1=sc.nextInt();
        System.out.println("Enter a Number 2:");
        int n2=sc.nextInt();
        int a=n1+n2;
        System.out.printf("Sum:%d",a);
        if(a%2==0)
            System.out.println("\nThe sum is even"); 
        else 
            System.out.println("The sum is odd");
    }
}
