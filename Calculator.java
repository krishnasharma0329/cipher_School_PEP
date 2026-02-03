import java.util.Scanner;

public class Calculator {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println(" calculator");
        System.out.print("Enter a no: ");
        double n1 = input.nextDouble();
        System.out.print("chose a operator (+, -, *, /): ");
        char operator = input.next().charAt(0);
        System.out.print("Enter 2nd n0: ");
        double n2 = input.nextDouble();
        double result;
        switch (operator) {
            case '+': result = n1 + n2; break;
            case '-': result = n1 - n2; break;
            case '*': result = n1 * n2; break;
            case '/':
                if (n2 != 0) {
                    result = n1 / n2;
                } else {
                    System.out.println("error.");
                    return;
                }
                break;
            default:
                System.out.println("error ");
                return;
        }
        System.out.printf("%.2f %c %.2f = %.2f%n", n1, operator, n2, result);
    }
}