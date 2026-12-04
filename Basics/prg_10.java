import java.util.Scanner;
class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a octal number:");
        String a = sc.next();
        int b= Integer.parseInt(a,8);
        System.out.println("Entered octal number in integer format:");  
        System.out.print(b);
    }
}
