public class seclarge {
    public static void main(String[] args)
    {
        int[] arr = {10,20,30,40,50};
        int largest = Integer.MIN_VALUE;
        int second_largest = Integer.MAX_VALUE;
        for(int i = 0;i<arr.length;i++)
        {
            if(arr[i]>largest)
            {
                second_largest = largest;
                largest = arr[i];
            }
            else if(arr[i]> second_largest && largest != arr[i]){
                second_largest = arr[i];
            }
        }
        if(second_largest == Integer.MIN_VALUE)
        {
            System.out.println("second largest not found");
        }
        else{
            System.out.println("found it : "+ second_largest);
        }
    }
    
}
