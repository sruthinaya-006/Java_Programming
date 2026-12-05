import java.util.*;
class Main {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a Number 1:");
        int num1=sc.nextInt();
        int a=num1%10;
        if(a%3==0)
            System.out.println("The last digit of the number is divisible by 3 "); 
        else 
            System.out.println("The last digit of the number is not divisible by 3");
    }
}
