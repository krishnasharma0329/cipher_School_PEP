public class sortarray {
    public static void main(String[] args)
    {
        int[] arr = {1,2,3,4,5};
        boolean issorted = true;
        for(int i = 0;i<arr.length - 1;i++)
        {
            if(arr[i] > arr[i+1])
            {
                issorted = false;
                break;
            }
        }
        if(issorted == true){
            System.out.println("array is sorted");
        }
        else{
            System.out.println("array is not sorted");
        }
    }
}
