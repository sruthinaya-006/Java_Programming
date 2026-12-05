import java.util.*;
class Main {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter Number 1:");
        int num1=sc.nextInt();
        System.out.println("Enter Number 2:");
        int num2=sc.nextInt();
        if(num1>num2)
            System.out.println("Number 1 is greater than Number 2");
        else if(num2>num1)
            System.out.println("Number 2 is greater than Number 1"); 
        else
            System.out.println("Both are equal");
    }
}
