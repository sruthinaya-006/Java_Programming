import java.util.*;
class Main {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a Number 1:");
        int n1=sc.nextInt();
        System.out.println("Enter a Number 2:");
        int n2=sc.nextInt();
        int a=n1%10;
        System.out.println("The last digit of number 1 is: "+a); 
        int b=n2%10;
        System.out.println("The last digit of number 2 is: "+b); 
        if(a==b)
             System.out.println("The two numbers have the same last digit");
        else
            System.out.println("The  two numbers does not have the same last digit");
    }
}
