import java.util.Scanner;
import java.util.Arrays;

public class Array {
    public static void main(String[] args) {
//        int a = 19;
//
//        String name = "Swaroop Mane";
//
//        int[] rnos = new int[5];
//        // new is used to create an object
//        int[] rnos2 = {23, 12, 45, 67, 89};
//        System.out.println(rnos[1]);
//        System.out.println(rnos2[1]);
//
//        String[] arr = new String[4];
//        System.out.println(arr[0]);
//        // Null is same as None in python
//        // Primitives are stored in the stack memory only but all other objects are stored in the heap memory.

        Scanner in = new Scanner(System.in);
//         array of primitives
        int[] arr = new int[5];
        arr[0] = 23;
        arr[1] = 45;
        arr[2] = 47;
        arr[3] = 12;
        arr[4] = 59;
//        System.out.println(arr[3]);

//        // input using for loops
//        for (int i = 0; i < arr.length; i++) {
//            arr[i] = in.nextInt();
//        }

//        System.out.println(java.util.Arrays.toString(arr));

//        // This is known as ForEach loop
        for (int num : arr) { // for every element in array, print the element
            System.out.print(num + " "); // here num represents element of the array
        }
//
//        for (int i = 0; i < arr.length; i++) {
//           System.out.print(arr[i] + " ");
//        }

//        // array of objects
//        String[] str = new String[4];
//        for (int i = 0; i < str.length; i++) {
//            str[i] = in.next();
//        }
//        for (String element : str) {
//            System.out.print(element + " ");
//        }
//        System.out.println(Arrays.toString(str));
//        str[1] = "Swaroop";
//        System.out.println(Arrays.toString(str));
    }
}