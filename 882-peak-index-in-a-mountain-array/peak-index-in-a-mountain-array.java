class Solution {
    public int peakIndexInMountainArray(int[] arr) {
        int low = 1;
        int high = arr.length - 2;
        
        while (low <= high) {
            int mid = low + (high - low) / 2;
            
            // Peak: strictly greater than both left and right neighbors
            if (arr[mid] > arr[mid - 1] && arr[mid] > arr[mid + 1]) {
                return mid;
            } 
            // Uphill slope: move right
            else if (arr[mid] < arr[mid + 1]) {
                low = mid + 1;
            } 
            // Downhill slope: move left
            else {
                high = mid - 1;
            }
        }
        
        return -1;
    }
}
