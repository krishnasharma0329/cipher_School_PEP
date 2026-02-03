
class Demo{
        int x = 14;
        int display(){
            System.out.println(x = x+1);
            return 0;
        }
}
public class refernce {
    public static void main(String[] args){
        Demo d1 = new Demo();
        System.out.println(d1);
        System.out.println(d1.display());
    }
}
