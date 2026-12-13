import java.util.Arrays;

public class Swap {
    public static void main(String[] args) {
//        int a = 10;
//        int b = 20;
//        swap(a, b);
//    }
//    static void swap(int num1, int num2) {
//        int temp = num1;
//        num1 = num2;
//        num2 = temp;
//        System.out.println(num1 + " " + num2);

        int[] arr = {1,3,23,9,10,11};
//        swap(arr,1,3);
        reverse(arr);
        System.out.println(Arrays.toString(arr));
    }
    static void reverse(int[] arr) {
        int start = 0;
        int end = arr.length - 1;
        while (start < end) {
            // swap
            swap(arr, start, end);
            start++;
            end--;
        }
    }
    static void swap(int[] arr, int index1, int index2) {
        int temp = arr[index2];
        arr[index2] = arr[index1];
        arr[index1] = temp;
    }
}