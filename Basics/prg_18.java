import java.util.Scanner;
class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter date:");
        int a = sc.nextInt();
        System.out.println("Enter month:");
        int b = sc.nextInt();
        System.out.println("Enter month:");
        int c = sc.nextInt();
        System.out.println("Entered date,monthand year in DD/MM/YYYY format:");  
        System.out.printf("%02d/%02d/%04d",a,b,c);
    }
}
