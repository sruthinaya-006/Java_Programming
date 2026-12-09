import java.util.*;
public class Main {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter the size of the array:");
        int n=sc.nextInt();
        int a=n-1;
        int temp;
        int arr[]=new int[n];
        for(int i=0;i<n;i++){
             System.out.printf("Enter the element %d of the array:",i+1);
            arr[i]=sc.nextInt();
        }
        for(int i=0;i<n/2;i++){
           temp=arr[a];
           arr[a]=arr[i];
          arr[i]=temp;
            a--;
       
        }
        
        System.out.print("Array after reversing:");
            for(int i=0;i<n;i++){
                System.out.print(arr[i]+" ");
            }
    }
    }
