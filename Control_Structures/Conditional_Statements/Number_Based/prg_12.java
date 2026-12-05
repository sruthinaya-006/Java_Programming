import java.util.*;
class Main {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a Number:");
        int n=sc.nextInt();
        int a=n%10;
        System.out.printf("The last digit is:%d\n",a);
        if(a%2==0)
            System.out.println("\nThe last digit is even"); 
        else 
            System.out.println("The last digit is odd");
    }
}
