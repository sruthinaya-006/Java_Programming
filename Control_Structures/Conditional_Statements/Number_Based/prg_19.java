import java.util.*;
class Main {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a Number 1:");
        int n1=sc.nextInt();
        System.out.println("Enter a Number 2:");
        int n2=sc.nextInt();
        int n=n1*n2;
        System.out.println("Product:"+n);
        if(n==0)
             System.out.println("Zero");
        else if(n>0)
             System.out.println("Product is a Positive number");  
        else
            System.out.println("Product is a Negative number");
    }
}
