import java.util.*;
class Main {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a Number:");
        int num1=sc.nextInt();
        if(num1/1000==0){
            if(num1/100!=0)
            System.out.println("The number is a 3-digit number"); 
            else
                System.out.println("The number is not a 3-digit number");
        }
        else 
            System.out.println("The number is not a 3-digit number");
    }
}
