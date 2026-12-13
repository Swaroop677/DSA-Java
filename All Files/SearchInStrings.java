import java.util.Arrays;

public class SearchInStrings {
    public static void main(String[] args) {
//        String name = "Swaroop";
//        char target = 'o';
//        System.out.println(search(name, target));
//        System.out.println(Arrays.toString(name.toCharArray()));
        int[] arr = {18, 12, -7, 3, 14, 28};
        System.out.println(min(arr));
//        int target = 234;
//        System.out.println(linearSearch3(arr, target, 1, 4));
    }
    // minimum in a array
    // assume arr.length != 0
    // return the minimum value in the array
    static int min(int[] arr) {
        int ans = arr[0];
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] < ans) {
                ans = arr[i];
            }
        }
        return ans;
    }

//    static int linearSearch3(int[] arr, int target, int start, int end) {
//        if(arr.length == 0) {
//            return -1;
//        }
//        // run a for loop
//        for (int index = start; index <= end; index++) {
//            // check for element at every index if it is = target
//            int element = arr[index];
//            if (element == target) {
//                return index;
//            }
//        }
//        // This line will execute if none of the return statements above have executed
//        // hence target not found
//        return -1;
//    }


//    static boolean search2(String str, char target) {
//        if (str.length() == 0) {
//            return false;
//        }
//
//        for(char ch : str.toCharArray()) {
//            if (ch == target) {
//                return true;
//            }
//        }
//        return false;
//    }


//    static boolean search(String str, char target) {
//        if (str.isEmpty()) {
//            return false;
//        }
//
//        for (int i = 0; i < str.length(); i++) {
//            if (target == str.charAt(i)) {
//                return true;
//            }
//        }
//        return false;
//    }
}
