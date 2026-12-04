import java.util.Scanner;
class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter first word:");
        String a = sc.next();
        System.out.println("Enter second word:");
        String b = sc.next();
        System.out.println("Entered words in double quotes:");  
        System.out.printf("\"%s\" \"%s\"",a,b );
    }
}
