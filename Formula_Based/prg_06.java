import java.util.*;
class Main {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter temperature in Fahrenheit:");
        double f=sc.nextDouble();
        System.out.println("Temperature in celsius:"+((f-32)*5/9));
    }
}
