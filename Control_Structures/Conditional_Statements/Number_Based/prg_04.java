import java.util.*;
class Main {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter Number 1:");
        int num1=sc.nextInt();
        System.out.println("Enter a Number 2:");
        int num2=sc.nextInt();
        int diff=num1-num2;
        System.out.printf("The difference between number 1 and number 2 is : %d",+diff);
        if(diff%2==0)
            System.out.println("The difference is a Even number"); 
        else 
            System.out.println("The difference is a Odd number");
    }
}
