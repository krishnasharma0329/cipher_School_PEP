public class firstoccurence {
    public static void main(String[] args)
    {
        int[] arr = {1,2,4,4,4,5};
        int target = 4;
        int start = 0;
        int end = arr.length - 1;
        int first = -1;
        while(start<=end){
            int mid = start - (end - start)/2;
            if(arr[mid] == target){
                first = mid;
                end = mid-1;
            }
        }
        
    }
}
