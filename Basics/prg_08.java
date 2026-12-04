import java.util.Scanner;
class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a integer:");
        int a = sc.nextInt();
        System.out.println("Entered integer in octal format:");  
        System.out.printf("%o",a);
    }
}
