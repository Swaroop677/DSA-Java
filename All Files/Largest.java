import java.util.Scanner;

public class Largest {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.println("Please a enter a number :");
        int a = in.nextInt();
        int b = in.nextInt();
        int c = in.nextInt();

        int max = a;
        if (b > max) {
            max = b;
        }
        if (c > max) {
            max = c;
        }

        System.out.println(max);

//         For Counting Occurrences
//        System.out.print("Enter a number :");
//        int n = in.nextInt();
//        int count = 0;
//        while (n > 0) {
//            int rem = n % 10;
//            if (rem == 5) {
//                count++;
//            }
//            n = n / 10;
//        }
//        System.out.println(count);

        //For Reverse
//        System.out.print("Enter a number :");
//        int n = in.nextInt();
//        int ans = 0;
//        while (n > 0) {
//            int rem = n % 10;
//            n /= 10;
//            ans = ans * 10 + rem;
//
//        }
//        System.out.println(ans);
    }
}
