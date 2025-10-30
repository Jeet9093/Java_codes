import java.util.Arrays;
import java.util.Scanner;

public class ArrayDsa {
    public static void main(String[] args) {
         int num = 5; // You can change this to any number
        int result = factorial(num);
        System.out.println("Factorial of " + num + " is: " + result);
        // int nums[] = {3,2,3}; 
        // majorityElement(nums); // print the result
        factorial();
       


        
    }
    public static void majorityElement(int[] nums) {
        Arrays.sort(nums);
        System.out.print(nums[nums.length / 2]);  // ✅ return the majority element
    }
    // Recursive method to calculate factorial
    public static int factorial(int n) {
        if (n == 0 || n == 1) {
            return 1; // Base case
        } else {
            return n * factorial(n - 1); // Recursive call
        }
    }
    // for loop method to calculate factorial
    public static void factorial(){
        Scanner scn = new Scanner(System.in);

        System.out.print("Enter the Number: ");

        int number = scn.nextInt();
        long fact = 1;
        for(int i=1; i<=number; i++){
            fact *= i;
        }
        System.out.printf("Factorial of %d = %d\n", number, fact);
    }

}
    
