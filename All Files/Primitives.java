import java.util.Scanner;

public class Primitives {
    public static void main(String[] args) {
//        int rollno = 64;
//        char letter = 'a';
//        float marks = 97.7f;
//        double largeDecimalNumber = 3454323432.34523;
//        long largeIntegerValue = 32948723984729347L;
//        boolean check = true;

        Scanner input = new Scanner(System.in);
//        System.out.print("Please enter some input :");
//        int rollno = input.nextInt();
//        System.out.println("Your roll number is " + rollno);

//        float marks = input.nextFloat();
//        System.out.println(marks);

        int num1 = input.nextInt();
        int num2 = input.nextInt();
        int sum = num1 + num2;
        System.out.println("Sum = " + sum);
    }
}