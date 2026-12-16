
import java.util.*;
public class Main {
    static int[] cvcount() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a string: ");
        String s = sc.nextLine();
        s = s.toLowerCase();
        int vcount = 0;
        int ccount = 0;
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u') {
                vcount++;
            }
            else if(ch>='a'&&ch<='z'){
                ccount++;
            }
        }
        int[] arr = new int[2];
        arr[0] = vcount;
        arr[1] = ccount;
        return arr;
    }
    public static void main(String[] args) {
        int arr[]=cvcount();
        System.out.println("Vowel count: " + arr[0]);
        System.out.println("Consonant count: " + arr[1]);
    }
}
