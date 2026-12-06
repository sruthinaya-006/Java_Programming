import java.util.*;
class Main {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the bill amount:");
        double b=sc.nextDouble();
        double d=0;
        System.out.println("Your bill amount is:"+b);
        if(b<1000)
            System.out.println("No discount");
        else if(b>=1000&&b<2000){
            d=b*5/100;
            System.out.println("Your bill amount after 5% discount:"+(b-d));
        }
        else if(b>=2000&&b<3000){
            d=b*10/100;
            System.out.println("Your bill amount after 10% discount:"+(b-d));
        }
        else if(b>=3000&&b<4000)
        {
             d=b*15/100;
            System.out.println("Your bill amount after 15% discount:"+(b-d));
        }
        else if(b>=4000&&b<5000){
             d=b*20/100;
            System.out.println("Your bill amount after 20% discount:"+(b-d));
        }
        else{
            d=b*25/100;
            System.out.println("Your bill amount after 25% discount:"+(b-d));
        }
    }
}
