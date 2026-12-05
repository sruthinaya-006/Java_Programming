import java.util.*;
class Main {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a Number:");
        int n=sc.nextInt();
        n = Math.abs(n);
        if(n==0)
             System.out.println("Zero");
        else if(n/10==0)
             System.out.println("Single digit number");
         else if(n/100==0)
             System.out.println("Two digit number");    
        else if(n/1000==0)
             System.out.println("Three digit number");    
        else
            System.out.println("The number has more than 3 digits");
    }
}
