import java.util.Scanner;
class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a ASCII value:");
        int a = sc.nextInt();
        char b=(char)a;
        System.out.println("Entered ASCII value in character format:");  
        System.out.print(b);
    }
}
