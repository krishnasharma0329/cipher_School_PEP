public class largestno {
    public static void main(String[] args)
    {
        int arr[] = {1,2,3,4,5}; //define the array
        int max = arr[0]; // define an empty arr
        for(int i=1;i<arr.length;i++) // begin a loop
        {
            if(arr[i]>max) 
            {
                max = arr[i];
            }
        }
        System.out.println("largest is: "+max);

    }
}
