
import java.util.*;
class Main {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter your marks:");
        int a=sc.nextInt();
        System.out.println((a<0||a>100)?"Invalid marks":(a>=35)?"Pass":"Fail");
    }
}
