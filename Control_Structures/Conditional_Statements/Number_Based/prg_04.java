import java.util.*;
class Main {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter Number 1:");
        int num1=sc.nextInt();
        System.out.println("Enter a Number 2:");
        int num2=sc.nextInt();
        int diff=num1-num2;
        if(diff%2==0)
            System.out.println("Even"); 
        else 
            System.out.println("Odd");
    }
}
