public class  linearSearch{
    public static void main(String[] args){
        int[] arr = {20,30,10,5,23};
        int target = 5;
        int index = -1;
        for(int i = 0;i<arr.length;i++)
        {
            if(arr[i] == target){
                index = i;
                break;
            }
        }
        System.out.println("target index:  "+ index);
    }
}
