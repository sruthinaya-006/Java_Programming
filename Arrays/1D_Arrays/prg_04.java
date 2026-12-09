import java.util.*;
public class Main {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter the size of the array:");
        int n=sc.nextInt();
        int arr[]=new int[n];
        int sum=0;
        for(int i=0;i<n;i++){
             System.out.printf("Enter the element %d of the array:",i+1);
            arr[i]=sc.nextInt();
        }
        for(int i=0;i<n;i++){
            if(i%2==0){
                sum=sum+arr[i];
            }
            else{
                sum=sum-arr[i];
            }
        }
  
        System.out.print(sum);
        
        
    }
}
