import java.util.Scanner;

public class twodarray {
    public static void main(String[] args){
        //declearing
        Scanner input = new Scanner(System.in);
        System.out.println("enter the no rows and col");
        int no_row = input.nextInt();
        int No_col = input.nextInt();
        int[][] arr = new int[no_row][No_col];
        //taking input of array
        System.out.println("input your array");
        for(int i=0;i<no_row;i++){
            for(int j=0;j<No_col;j++){
                arr[i][j] = input.nextInt();
            }
        }
        for(int i=0;i<no_row;i++){
            for(int j=0;j<No_col;j++){
                System.out.print(arr[i][j]+" ");
            }
            System.out.println();
        }

        
    }
}
