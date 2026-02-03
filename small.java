public class small {
    public static void main(String[] args)
    {
        int[] arr = {7,9,2,4,6};
        int small = arr[0];
        for(int i = 1; i< arr.length;i++)
        {
            if(arr[i] <  small)
            {
                small = arr[i];
            }

        }
        System.out.println(small);
    }
}
