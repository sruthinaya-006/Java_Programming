
import java.util.*;
public class Main {
    static int smax(int[] arr) {
        int max = Integer.MIN_VALUE;
        int smax = Integer.MIN_VALUE;
        for (int i = 0; i<arr.length; i++) {
            if (arr[i]>max) {
                 smax=max;
                max=arr[i];
            }
            else if(arr[i]<max&&arr[i]>smax){
                smax=arr[i];
            }
        }
        return smax;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number of elements:");
        int n=sc.nextInt();
        int[] arr=new int[n]; 
        for(int i=0;i<arr.length;i++){
            System.out.printf("Enter element %d of the array: ",i+1);
            arr[i]=sc.nextInt();
        }
        System.out.print("Second largest element in the array: ");
        System.out.println(smax(arr));
    }
}
