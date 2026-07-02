package InterviewPreparation;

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
    }
}
