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
        HashSet<Integer> set=new HashSet<>();
        for(int i=0;i<n;i++){
        if(set.contains(arr[i])){
            System.out.println("Array contains duplicate elements");
            return;
            
        }
       set.add(arr[i]);
        }
        System.out.printf("Array does not contains duplicate elements");
    }
}
