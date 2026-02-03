public class BinarySearch {
    public static void main(String[] args) {

        int[] arr = {2, 5, 8, 12, 16, 23}; // must be sorted
        int target = 12;

        int start = 0;
        int end = arr.length - 1;
        int index = -1;

        while(start <= end) {

            int mid = start + (end - start) / 2;

            if(arr[mid] == target) {
                index = mid;
                break;
            }
            else if(arr[mid] < target) {
                start = mid + 1;
            }
            else {
                end = mid - 1;
            }
        }

        if(index != -1) {
            System.out.println("Element found at index: " + index);
        } else {
            System.out.println("Element not found");
        }
    }
}
