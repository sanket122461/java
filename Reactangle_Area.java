import java.util.Scanner;
public class Reactangle_Area{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Your length");
        int length= sc.nextInt();
        System.out.println("Enter Your breadth");
        int breadth= sc.nextInt();
        int area = length * breadth;
        System.out.println("The area of the rectangle is " + area);

    }
}