import java.util.*;
class Main {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter temperature in celsius:");
        double c=sc.nextDouble();
        System.out.println("Temperature in Fahrenheit:"+((c*9)/5+32));
    }
}
