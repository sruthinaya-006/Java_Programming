import java.util.*;
class Main {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a Number:");
        int n=sc.nextInt();
        if(n%3==0 || n%7==0)
            System.out.println("The number is divisible by either 3 or 7"); 
        else
            System.out.println("The number is not divisible by either 3 or 7");
            
    }
}
