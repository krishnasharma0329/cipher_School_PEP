import java.util.Scanner;

/*public class loop {
    public static void main(String[] args){
        Scanner Input = new Scanner(System.in);
        System.out.println("Enter num of rows ans columb");
        int no_r = Input.nextInt();
        //int no_c = input.nextInt();
        for(int i = 1;i<=no_r;i++){
            for(int j= 1;j<=i;j++){
                System.out.print(" * ");
            }
            System.out.println();
        }
        

    }
}
*/
// patten = 1,22,333,4444

/*public class loop {
   public static void main(String[] args){
        Scanner Input = new Scanner(System.in);
        System.out.println("Enter num ");
        int m =1;
        int no_r = Input.nextInt();
        //int no_c = input.nextInt();
        for(int i = 1;i<=no_r;i++){
            for(int j= 1;j<=i;j++){
                System.out.print(m);
                m++;
            }
            System.out.println();
        }
        

    }
}*/

// print the A,AB,ABC pattern

/*public class loop{
   public static void main(String[] args){
        int no_r = 4;
        //char c = 'A';
        for(int i=0;i<=no_r;i++){
            for(int j = 0;j<=i;j++){
                System.out.print((char)('A'+j)+" ");
            }
            System.out.println();

        }
    }
}
*/
// print the floysd's pattern

public class loop{
    public static void main(String[] args){
        int no = 1;
        int no_rows = 5;
        for(int i = 1;i<=no_rows ;i++){
            for(int j=0;j<i;j++){
                System.out.print(no);
                no++;
            }
            System.out.println();
        }
    }

}