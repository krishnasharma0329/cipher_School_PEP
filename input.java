import java.util.Scanner;

public class input {
    public static void main(String[] args)
    {
        Scanner Input = new Scanner(System.in);
        int[] arr = new int[4];
        for(int i = 0;i< arr.length;i++)
        {
            arr[i] = Input.nextInt();
        }

        // printing the value
        int max = arr[0];
        for(int i = 1; i< arr.length;i++)
        {
            if(arr[i] > max){
                max = arr[i];
            }
        }
        System.out.println("size of arr: " + arr.length);
        System.out.println("largest no: "+ max);

    }
}
