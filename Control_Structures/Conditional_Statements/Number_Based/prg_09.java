import java.util.*;
class Main {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a Number:");
        int n=sc.nextInt();
        if((n&1)==0)
            System.out.println("The number is even"); 
        else 
            System.out.println("The number is odd");
    }
}
