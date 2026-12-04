import java.util.*;
class Main {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter radius of a circle:");
        double r=sc.nextDouble();
        System.out.println("The circumference of the circle:"+(Math.PI*2*r));
    }
}
