import java.util.Scanner;

public class RecursiveProduct {
    
    // Recursive method to calculate the product of an array
    public static int product(int[] numbers, int index) {
        // Base case: when we reach the last number
        if (index == numbers.length - 1) {
            return numbers[index];
        }
        // Recursive case: multiply current number by the product of the rest
        return numbers[index] * product(numbers, index + 1);
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int[] numbers = new int[5];

        System.out.println("Enter 5 numbers:");

        // User input
        for (int i = 0; i < 5; i++) {
            numbers[i] = input.nextInt();
        }

        // Compute product using recursion
        int result = product(numbers, 0);

        System.out.println("The product of all five numbers is: " + result);
    }
}
