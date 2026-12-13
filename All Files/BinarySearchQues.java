public class BinarySearchQues {
    public static void main(String[] args) {
//        // Q1. Find the Ceiling of a given number.
//        int[] arr = {2,3,5,9,14,16,18};
//        int target = 15;
//        int ans = ceiling(arr, target);
//        System.out.println(ans);
//
//        // Q2. Find the Floor of a given number.
//        int[] arr2 = {2,3,5,9,14,16,18};
//        int target2 = 15;
//        int ans2 = floor(arr2, target2);
//        System.out.println(ans2);
//
//
//        // Q3. Find the smallest letter greater than target.
////        char[] letters = {"z", "a", "b", "f"};
////        char target3 = "z";
//        char[] letters = {'c', 'f', 'j'};
//        char target3 = 'a';
//        char ans3 = smallestLetter(letters, target3);
//        System.out.println(ans3);


        // Q4. Find the first and the last position of a number.

    }

    // return the index of smallest no. >= target
    static int ceiling(int[] arr, int target) {

        // but what if the target is greater than the greatest number in the array
        if (target > arr[arr.length - 1]) {
            return -1;
        }
        int start = 0;
        int end = arr.length - 1;

        while (start <= end) {
            // find the middle element
//            int mid = (start + end) / 2; // might be possible that start + end exceeds the range of int.
            int mid = start + (end - start) / 2;

            if (target < arr[mid]) {
                end = mid - 1;
            } else if (target > arr[mid]) {
                start = mid + 1;
            } else {
                return mid;
            }
        }
        return start;
    }

    // return index: greatest number <= target
    static int floor(int[] arr, int target) {
        int start = 0;
        int end = arr.length - 1;

        while (start <= end) {
            // find the middle element
//            int mid = (start + end) / 2; // might be possible that start + end exceeds the range of int.
            int mid = start + (end - start) / 2;

            if (target < arr[mid]) {
                end = mid - 1;
            } else if (target > arr[mid]) {
                start = mid + 1;
            } else {
                return mid;
            }
        }
        return end;
    }


    // Q3. Find the smallest letter greater than target.
    // return the index of smallest no. >= target
    static char smallestLetter(char[] letters, char target) {

        int start = 0;
        int end = letters.length - 1;

        while (start <= end) {
            // find the middle element
//            int mid = (start + end) / 2; // might be possible that start + end exceeds the range of int.
            int mid = start + (end - start) / 2;

            if (target < letters[mid]) {
                end = mid - 1;
            } else {
                start = mid + 1;
            }
        }
        return letters[start % letters.length];
    }


    // Q4. Find the first and the last position of a number.
    static int[] searchRange(int[] nums, int target) {

        int[] ans = {-1, -1};

        // check for first occurrence of target first.
        ans[0] = search(nums, target, true);
        if (ans[0] != -1) {
            ans[1] = search(nums, target, false);
        }

        return ans;
    }


    // this function just returns the index value of target.
    static int search(int[] nums, int target, boolean findStartIndex) {
        int ans = -1;

        int start = 0;
        int end = nums.length - 1;

        while (start <= end) {
            // find the middle element
//            int mid = (start + end) / 2; // might be possible that start + end exceeds the range of int.
            int mid = start + (end - start) / 2;

            if (target < nums[mid]) {
                end = mid - 1;
            } else if (target > nums[mid]) {
                start = mid + 1;
            } else {
                // potential ans found
                ans = mid;
                if (findStartIndex) {
                    end = mid - 1;
                } else {
                    start = mid + 1;
                }
            }
        }
        return ans;
    }
}
