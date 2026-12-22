class Solution {
    public int search(int[] nums, int target) {
        return bs(nums, target, 0, nums.length - 1);
    }

    private int bs(int[] arr, int target, int low, int high) {
        if (low > high) {
            return -1;
        }

        int mid = low + (high - low) / 2;

        if (arr[mid] == target) {
            return mid;
        }

        // CASE A: Left half is sorted -> Check LEFT bounds (arr[low] to arr[mid])
        if (arr[low] <= arr[mid]) {
            if (target >= arr[low] && target < arr[mid]) {
                return bs(arr, target, low, mid - 1); // <-- Goes LEFT first
            } else {
                return bs(arr, target, mid + 1, high); // <-- Goes RIGHT second
            }
        }
        // CASE B: Right half is sorted -> Check RIGHT bounds (arr[mid] to arr[high])
        else {
            if (target > arr[mid] && target <= arr[high]) {
                return bs(arr, target, mid + 1, high); // <-- Goes RIGHT first
            } else {
                return bs(arr, target, low, mid - 1); // <-- Goes LEFT second
            }
        }

    }
}
