import java.util.Scanner;

public class Functions {
    public static void main(String[] args) {
        int ans = sum(5, 10);
        System.out.println("The Sum is :" + ans);
    }

    /*
    Syntax of a function:-

        return_type name () {
            "Body"
        }
        return_type is the type of the value that is returned at the end of the function.
        value of return type is anything that is returned in the function.
        if you don't want to return anything you use void.
     */

    static int sum(int num1, int num2) {
        Scanner in = new Scanner(System.in);
//        int num1, num2, sum;
//
//        System.out.print("Enter number 1 :");
//        num1 = in.nextInt();
//        System.out.print("Enter number 2 :");
//        num2 = in.nextInt();
        return num1 + num2;
    }
}