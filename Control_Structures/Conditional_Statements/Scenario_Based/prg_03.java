import java.util.*;
class Main {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter your age:");
        double a=sc.nextDouble();
        if(a>=60)
            System.out.println(" You are eligible for senior citizen benefits");
            
        else{
            System.out.println("You are not eligible for senior citizen benefits");
        }
    }
}
