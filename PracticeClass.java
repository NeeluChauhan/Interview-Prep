package InterviewPreparation;

import java.util.Scanner;

public class PracticeClass{
    public static void main(String[] args) {
        // Swapping two numbers
        int a= 5;
        int b=3;
        System.out.println("Before swapping: a= " +a+ " and b= " +b);
        int temp;
        temp= a;
        a=b;
        b= temp;
        System.out.println("After swapping: a= " +a+ " and b= " +b);

        // Area of circle
        int radius= 7;
        double area= Math.PI * radius* radius;
        System.out.println("Area of the circle is: " +area);

        // convert celsius to fahrenheit
        double celsuis= 38.5;
        double fahrenheit= (celsuis* 9/5) + 32;
        System.out.println("Fahrenheit= " +fahrenheit);

        // Type casting
        float num= 5.8f;
        System.out.println("Type casting: " +(int)num);

        // Input Output exercise
        Scanner sc= new Scanner(System.in);
        System.out.print("Enter your name: ");
        String name= sc.nextLine();
        System.out.print("Your age: ");
        int age= sc.nextInt();
        System.out.println(name+ " : " +age);
    }
}
