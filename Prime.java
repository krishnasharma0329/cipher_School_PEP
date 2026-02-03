public class Prime {
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5, 9, 15}; // Added a few more to test!

        for (int i = 0; i < arr.length; i++) {
            int num = arr[i];
            boolean isPrime = true;

            // 1 is a special case: it is not prime
            if (num <= 1) {
                isPrime = false;
            } else {
                // Check divisors from 2 up to num - 1
                for (int j = 2; j < num; j++) {
                    if (num % j == 0) {
                        // Found a divisor! What should we do to our flag here?
                        // (Your code goes here)
                    }
                }
            }

            if (isPrime) {
                System.out.println(num + " is a prime number.");
            } else {
                System.out.println(num + " is NOT a prime number.");
            }
        }
    }
}