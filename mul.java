import java.util.Scanner;

public class SumArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Step 1: Ask user how many numbers
        System.out.print("Enter how many numbers you want to add: ");
        int n = sc.nextInt();

        int[] numbers = new int[n];
        int sum = 0;

        // Step 2: Take input for each number
        for (int