import java.util.*;
public class Main {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter the size of the array:");
        int n=sc.nextInt();
        int arr[]=new int[n];
        int j=0;
        int temp;
        for(int i=0;i<n;i++){
             System.out.printf("Enter the element %d of the array:",i+1);
            arr[i]=sc.nextInt();
        }
        for(int i=0;i<n;i++){
            if(arr[i]<0){
              arr[i]=0;
            }
       
        }
        
        System.out.print("Array after replacing negative number with zero:");
            for(int i=0;i<n;i++){
                System.out.print(arr[i]+" ");
            }
    }
    }
