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
         int arr2[]=new int[n];
        for(int i=0;i<n;i++){
             arr2[i]=arr[n-1-i];
         
        }
  
              for(int i=0;i<n;i++){
                System.out.print(arr2[i]+" ");
            }
        
    }
}
