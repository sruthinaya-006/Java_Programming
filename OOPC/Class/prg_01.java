import java.util.*;
class Employee{
    int id;
    String name;
    float salary;
    String designation;
    void display(){
        System.out.println("Employee Name:"+name);
        System.out.println("Employee id:"+id);
        System.out.println("Employee salary:"+salary);
        System.out.println("Employee designation:"+designation);
    }
}
public class Main {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the number of Employees:");
        int n=sc.nextInt();
        Employee e[]=new Employee[n];
        for(int i=0;i<n;i++){
            System.out.println("Enter the Employee id:");
            int id=sc.nextInt();
            System.out.println("Enter the Employee salary:");
            float salary=sc.nextFloat();
            System.out.println("Enter the Employee name:");
            String name=sc.next();
            System.out.println("Enter the Employee designation:");
            String designation=sc.next();
            e[i]=new Employee();
            e[i].id=id;
            e[i].name=name;
            e[i].salary=salary;
            e[i].designation=designation;
            
        }
        for(int i=0;i<n;i++){
            e[i].display();
        }
    }
}
