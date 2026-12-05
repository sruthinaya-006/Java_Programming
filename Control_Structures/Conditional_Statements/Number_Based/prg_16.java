import java.util.*;
class Main {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a Number:");
        int n=sc.nextInt();
        if(n%2==0 && n%5==0){
            if(n%8!=0)
            System.out.println("The number is divisible by both 2 and 5 but not by 8"); 
        else
            System.out.println("The number is divisible by 2,5 and also 8");
        }
    else
            System.out.println("The number is not divisible by both 2 and 5");
    }
}
