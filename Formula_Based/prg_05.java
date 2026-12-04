import java.util.*;
class Main {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter x1:");
        double x1=sc.nextDouble();
        System.out.println("Enter y1:");
        double y1=sc.nextDouble();
        System.out.println("Enter x2:");
        double x2=sc.nextDouble();
        System.out.println("Enter y2:");
        double y2=sc.nextDouble();
        System.out.println("Distance between two points:"+Math.sqrt(Math.pow(x2-x1,2)+Math.pow(y2-y1,2)));
    }
}
