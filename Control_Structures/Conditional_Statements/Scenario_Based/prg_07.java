
import java.util.*;

class Main {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        System.out.println("Enter electricity units consumed:");
        double a=sc.nextDouble();

        double b=0;
        double s=0;

        if(a>=0 && a<=100) {
            b=0;
        }
        else if(a>100 && a<=300) {
            b=(a-100)*5;
        }
        else if(a>300) {
            b=(200*5)+((a-300)*10);
        }

        if(a>500) {
            s=b*10/100;
        }

        System.out.println("Electricity bill amount: Rs."+b);
        System.out.println("Surcharge amount: Rs."+s);
        System.out.println("Total bill amount: Rs."+(b+s));
    }
}
