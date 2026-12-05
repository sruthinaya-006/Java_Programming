import java.util.*;
class Main {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a Number 1:");
        int num1=sc.nextInt();
        System.out.println("Enter a Number 2:");
        int num2=sc.nextInt();
        System.out.println("Enter a Number 3:");
        int num3=sc.nextInt();
        if(num1>num2 && num1>num3)
            System.out.println("The number 1 is the greatest "); 
        else if(num2>num3)
            System.out.println("The number 2 is the greatest "); 
        else 
            System.out.println("The number 3 is the greatest");
    }
}
