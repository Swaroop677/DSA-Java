public class BinarySearch {
    public static void main(String[] args) {
        int[] arr = {-20,-10,-3,0,2,3,4,15,16,22,23};
        int target = 22;
        int ans = BinarySearch(arr, target);
        System.out.println("The target is at the index :" + ans);
    }

    // return the index
    // return -1 if it does not exist
    static int BinarySearch(int[] arr, int target) {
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
        return -1;
    }
}