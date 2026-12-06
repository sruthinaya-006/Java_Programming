import java.util.*;
class Main {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter your age:");
        double a=sc.nextDouble();
        if(a>=18){
            System.out.println("Do you have voter id (yes/no):");
            sc.nextLine();
            String v=sc.nextLine();
            if(v.equals("yes"))
            System.out.println("Eligible for voting");
                else
                System.out.println("Not Eligible for voting");
        }
        else{
            System.out.println("Not Eligible for voting");
        }
    }
}
