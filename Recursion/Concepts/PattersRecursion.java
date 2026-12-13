package Recursion;

import java.util.ArrayList;
import java.util.Arrays;

// Video No:29 - Recursion - Pattern Questions
public class PattersRecursion {
    public static void main(String[] args) {
//        triangle(4, 0);
//        triangle2(4, 0);

        int[] arr = {4, 3, 5, 2, 1};
//        bubbleSort(arr, arr.length - 1, 0);
//        System.out.println(Arrays.toString(arr));

        selection(arr, arr.length, 0, 0);
        System.out.println(Arrays.toString(arr));
    }

    static void triangle(int r, int c){
        if (r == 0){
            return;
        }
        if (c < r){
            System.out.print("*");
            triangle(r, c+1);
        } else {
            System.out.println();
            triangle(r-1, 0);
        }
    }

    static void triangle2(int r, int c){
        if (r == 0){
            return;
        }
        if (c < r){
            triangle2(r, c+1);
            System.out.print("*");
        } else {
            triangle2(r-1, 0);
            System.out.println();
        }
    }

    // Bubble Sort Using Recursion
    static void bubbleSort(int[] arr, int r, int c){
        if (r == 0){
            return;
        }
        if (c < r){
            if (arr[c] > arr[c+1]){
                // swap
                int temp = arr[c];
                arr[c] = arr[c+1];
                arr[c+1] = temp;
            }

            bubbleSort(arr, r, c+1);
        } else {
            bubbleSort(arr, r-1, 0);
        }
    }

    // Selection Sort Using Recursion
    static void selection(int[] arr, int r, int c, int max){
        if (r == 0){
            return;
        }
        if (c < r){
            if (arr[c] > arr[max]){
                selection(arr, r, c+1, c);
            } else {
                selection(arr, r, c+1, max);
            }
        } else {
            int temp = arr[max];
            arr[max] = arr[r-1];
            arr[r-1] = temp;
            selection(arr,r-1, 0, 0);
        }
    }
}
