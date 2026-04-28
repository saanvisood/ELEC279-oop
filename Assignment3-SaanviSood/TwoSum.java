/* Student name: Saanvi Sood
Student number: 20459726
Submission date: 02/04/2026
Course code: ELEC 279 */

import java.util.HashSet;
import java.util.Scanner;

public class TwoSum {
    public static void main(String[] args) {
        // getting user input by creating Scanner object
        Scanner input = new Scanner(System.in);
        System.out.println("Enter the array size (2 >= size < 100), " +
        "numbers in the array, and the target sum " +
        "(in that order):");

        // getting and validating size
        int size;
        while (true) {
            size = input.nextInt();
            // exit loop if size is valid
            if (size >= 2 && size < 100) {
                break;
            }
            // keep prompting user for valid size until entered
            else {
                System.out.println("The array size is not at least two " +
                "or is 100 or greater. Please try again:");
            }
        }
        
        // getting array ints and adding to array
        int[] array = new int[size];
        for (int i = 0; i < size; i++) {
            array[i] = input.nextInt();
        }
        
        // getting target sum
        int target = input.nextInt();

        // calling twoSum method
        boolean result = twoSum(array, target);
    }

    public static boolean twoSum(int[] array, int target) {
        // creating HashSet
        HashSet<Integer> set = new HashSet<>();

        // only using one for loop to achieve O(n) complexity
        // 'for-each' loop since we want to traverse array
        for (int i : array) {
            // calculating complement (what is needed to sum with i to get target)
            int complement = target - i;
            // if HashSet set has complement, pair found, so print pair and return true
            if (set.contains(complement)) {
                System.out.println(i + " " + complement);
                return true;
            }
            /* if pair not found yet, add traversed element to set 
            so we can include it in next iteration's complement search */
            set.add(i);
        }
        // if no pair found, return false
        System.out.println("No pairs found.");
        return false;
    }
}