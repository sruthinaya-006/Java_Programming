import java.util.Scanner;
class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a character:");
        char a = sc.next().charAt(0);
        int b=(int)a;
        System.out.println("Entered character in ASCII format:");  
        System.out.print(b);
    }
}
