import java.util.Scanner;
class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a hexadecimal number:");
        String a = sc.next();
        int b= Integer.parseInt(a,16);
        System.out.println("Entered hexadecimal number in integer format:");  
        System.out.print(b);
    }
}
