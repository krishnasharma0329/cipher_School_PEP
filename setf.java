import java.util.HashSet;
import java.util.Set;

public class setf {
    public static void main(String[] args){
        Set<String> s = new HashSet<String>();
        s.add("d");
        s.add("s");
        s.add("e");
        System.out.println(s);
        String ch = "q";
        System.out.println(s.contains(ch));
        String re = "s";
        s.remove(re); 
        System.out.println(s);


    }
}
