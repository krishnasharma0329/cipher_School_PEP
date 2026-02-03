public class CountVowels {
    public static void main(String[] args) {

        String s = "Krishna";
        int count = 0;

        s = s.toLowerCase(); // convert to lowercase for easy checking

        for(int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);

            if(ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u') {
                count++;
            }
        }

        System.out.println("Number of vowels: " + count);
    }
}
