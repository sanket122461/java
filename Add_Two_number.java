import java.util.Scanner;
public class Add_Two_Number{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("ENter Your First Number");
        int a= sc.nextInt();
        System.out.println("Enter Your Second Number");
        int b= sc.nextInt();
        int sum = a + b;
        System.out.println("The sum of two number is " + sum);


    }
}