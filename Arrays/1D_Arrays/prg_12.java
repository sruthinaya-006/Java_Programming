import java.util.*;
public class Main {
    public static void main(String[] args) {
         Scanner sc=new Scanner(System.in);
        System.out.println("Enter the size of the array:");
        int n=sc.nextInt();
        int arr[]=new int[n];
        for(int i=0;i<n;i++){
             System.out.printf("Enter the element %d of the array:",i+1);
            arr[i]=sc.nextInt();
        }
        int min=arr[0];
        
        for(int i=0;i<n;i++){
            if(arr[i]<min){
                min=arr[i];
            }
        }
        System.out.printf("Minimun element in the  array:"+min);
    }
}
