import java.util.ArrayList;
import java.util.Arrays;

public class Solutions {

    /**
     * Exercise 1: Return true if the planet can destroy all asteroids
     * in some collision order; otherwise return false.
     */
    public static boolean canDestroyAll(int mass, int[] asteroids) {
        Arrays.sort(asteroids); // Best next move always for this situation
        boolean destroyed = true;
        int i = 0;
        while (i < asteroids.length && destroyed == true) {
            if (mass >= asteroids[i]) {
                mass += asteroids[i];
                i++;
            } else { // Accumulative mass < next asteroid, break loop
                destroyed = false;
            }
        }
        return destroyed;
    }
    /**
     * Exercise 2: Modify values in place using a modified merge sort.
     * Numbers divisible by k must come first in ascending order,
     * followed by the remaining numbers in ascending order.
     */

    public static void modifiedMergeSort(int[] values, int k) {
        recursiveSort(values, 0, values.length - 1, k);
    }

    private static void recursiveSort(int[] values, int left, int right, int k) {
        // A range with zero or one element is already sorted.
        if (left >= right) return;
        int mid = left + (right - left) / 2;
        // Sort each half before combining them.
        recursiveSort(values, left, mid, k);
        recursiveSort(values, mid + 1, right, k);
        mergeRange(values, left, mid, right, k);
    }


    private static void mergeRange(int[] values, int left, int mid, int right, int k) {
        // Temporary array to hold the merged, sorted elements
        int[] temp = new int[right - left + 1];

        // i tracks the left half, j tracks the right half,
        // and l tracks the next position in temp
        int i = left, j = mid + 1, l = 0;

        // Compare the front elements of both halves until one is exhausted
        while (i <= mid && j <= right) {

            // Check whether each number is divisible by k
            boolean leftDivisible = values[i] % k == 0;
            boolean rightDivisible = values[j] % k == 0;

            // If only one is divisible, prioritize that number
            if (leftDivisible != rightDivisible) {
                if (leftDivisible) {
                    temp[l++] = values[i++];
                } else {
                    temp[l++] = values[j++];
                }

            } else {
                // If both have the same divisibility status,
                // take the smaller number to maintain ascending order
                // If we get this far, and neither are divisible, it's okay
                // because of the recursive sorting nature of the algo
                if (values[i] <= values[j]) {
                    temp[l++] = values[i++];
                } else {
                    temp[l++] = values[j++];
                }
            }
        }
        // Append any remaining elements from the non-exhausted half
        // These elements are already sorted according to specs
        while (i <= mid) temp[l++] = values[i++];
        while (j <= right) temp[l++] = values[j++];

        // Copy the merged result back into the original array
        System.arraycopy(temp, 0, values, left, temp.length);
    }
    

    public static void main(String[] args) {
        // Exercise 1 Tests //
        // 1. Example 1: mass=10, asteroids={3, 9, 19, 5, 21}; expected true.
        
        // Initialize test values
        int mass1 = 10;
        int asteroids1[] = {3, 9, 19, 5, 21};
        int[] originalAsteroids1 = asteroids1.clone(); // Clone original because the list is sorted in place during call
        boolean expected1 = true;

        // Call method with test params and check if passed
        boolean actual1 = canDestroyAll(mass1, asteroids1);
        boolean test1pass = expected1 == actual1; 
        
        // Print output
        System.out.println("===== EXERCISE 1 TESTS ===== \n");
        System.out.println("===== Test 1: Example 1 =====");
        System.out.println("Input: mass=" + mass1 + ", asteroids=" + Arrays.toString(originalAsteroids1));
        System.out.println("Expected: " + expected1);
        System.out.println("Actual: " + actual1);
        System.out.println("Passed: " + test1pass + "\n");

        // 2. Example 2: mass=5, asteroids={4, 9, 23, 4}; expected false.

        // Initialize test values
        int mass2 = 5;
        int asteroids2[] = {4, 9, 23, 4};
        int[] originalAsteroids2 = asteroids2.clone(); // Clone original because the list is sorted in place during call
        boolean expected2 = false;

        // Call method with test params and check if passed
        boolean actual2 = canDestroyAll(mass2, asteroids2);
        boolean test2pass = expected2 == actual2; 
        
        // Print output
        System.out.println("===== Test 2: Example 2 =====");
        System.out.println("Input: mass=" + mass2 + ", asteroids=" + Arrays.toString(originalAsteroids2));
        System.out.println("Expected: " + expected2);
        System.out.println("Actual: " + actual2);
        System.out.println("Passed: " + test2pass + "\n");
        

        // 3. Planet can destroy every asteroid immediately.
        // Mass > every asteroid

        // Initialize test values
        int mass3 = 100;
        int asteroids3[] = {4, 2, 3, 5, 8, 1, 6, 7};
        int[] originalAsteroids3 = asteroids3.clone(); // Clone original because the list is sorted in place during call
        boolean expected3 = true;

        // Call method with test params and check if passed
        boolean actual3 = canDestroyAll(mass3, asteroids3);
        boolean test3pass = expected3 == actual3; 
        
        // Print output
        System.out.println("===== Test 3: Planet can destroy every asteroid immediately =====");
        System.out.println("Input: mass=" + mass3 + ", asteroids=" + Arrays.toString(originalAsteroids3));
        System.out.println("Expected: " + expected3);
        System.out.println("Actual: " + actual3);
        System.out.println("Passed: " + test3pass + "\n");

        // 4. Initial planet mass is smaller than every asteroid.

        // Initialize test values
        int mass4 = 1;
        int asteroids4[] = {80, 5, 40, 10, 6, 11, 25, 8};
        int[] originalAsteroids4 = asteroids4.clone(); // Clone original because the list is sorted in place during call
        boolean expected4 = false;

        // Call method with test params and check if passed
        boolean actual4 = canDestroyAll(mass4, asteroids4);
        boolean test4pass = expected4 == actual4; 
        
        // Print output
        System.out.println("===== Test 4: Initial planet mass is smaller than every asteroid =====");
        System.out.println("Input: mass=" + mass4 + ", asteroids=" + Arrays.toString(originalAsteroids4));
        System.out.println("Expected: " + expected4);
        System.out.println("Actual: " + actual4);
        System.out.println("Passed: " + test4pass + "\n");

        // 5. Planet mass becomes exactly equal to an asteroid mass.

        // Initialize test values
        int mass5 = 3;
        int asteroids5[] = {20, 5, 2, 10,};
        int[] originalAsteroids5 = asteroids5.clone(); // Clone original because the list is sorted in place during call
        boolean expected5 = true;

        // Call method with test params and check if passed
        boolean actual5 = canDestroyAll(mass5, asteroids5);
        boolean test5pass = expected5 == actual5; 
        
        // Print output
        System.out.println("===== Test 5: Planet mass becomes exactly equal to an asteroid mass =====");
        System.out.println("Input: mass=" + mass5 + ", asteroids=" + Arrays.toString(originalAsteroids5));
        System.out.println("Expected: " + expected5);
        System.out.println("Actual: " + actual5);
        System.out.println("Passed: " + test5pass + "\n");

        // 6. Duplicate asteroid masses.
        
        // Initialize test values
        int mass6 = 5;
        int asteroids6[] = {3, 3, 3, 1, 1, 1, 7, 7, 7};
        int[] originalAsteroids6 = asteroids6.clone(); // Clone original because the list is sorted in place during call
        boolean expected6 = true;

        // Call method with test params and check if passed
        boolean actual6 = canDestroyAll(mass6, asteroids6);
        boolean test6pass = expected6 == actual6; 
        
        // Print output
        System.out.println("===== Test 6: Duplicate asteroid masses =====");
        System.out.println("Input: mass=" + mass6 + ", asteroids=" + Arrays.toString(originalAsteroids6));
        System.out.println("Expected: " + expected6);
        System.out.println("Actual: " + actual6);
        System.out.println("Passed: " + test6pass + "\n");

        // Exercise 2 Tests //
        // 1. values={10, 3, 25, 8, 6}, k=5;
        //    expected {10, 25, 3, 6, 8}.

        // Initialize test values
        int k1 = 5;
        int[] values1 = {10, 3, 25, 8, 6};
        int[] originalValues1 = values1.clone();
        int[] expectedValues1 = {10, 25, 3, 6, 8};

        // Call method with test params and check if passed
        modifiedMergeSort(values1, k1);
        boolean test1Exercise2Pass = Arrays.equals(expectedValues1, values1);

        // Print output
        System.out.println("===== EXERCISE 2 TESTS ===== \n");
        System.out.println("===== Test 1: Example 1 =====");
        System.out.println("Input: k=" + k1 + ", values=" + Arrays.toString(originalValues1));
        System.out.println("Expected: " + Arrays.toString(expectedValues1));
        System.out.println("Actual: " + Arrays.toString(values1));
        System.out.println("Passed: " + test1Exercise2Pass + "\n");

        // 2. values={30, 45, 22, 9, 18, 39, 6, 12}, k=6;
        //    expected {6, 12, 18, 30, 9, 22, 39, 45}.

        // Initialize test values
        int k2 = 6;
        int[] values2 = {30, 45, 22, 9, 18, 39, 6, 12};
        int[] originalValues2 = values2.clone();
        int[] expectedValues2 = {6, 12, 18, 30, 9, 22, 39, 45};

        // Call method with test params and check if passed
        modifiedMergeSort(values2, k2);
        boolean test2Exercise2Pass = Arrays.equals(expectedValues2, values2);

        // Print output
        System.out.println("===== Test 2: Example 2 =====");
        System.out.println("Input: k=" + k2 + ", values=" + Arrays.toString(originalValues2));
        System.out.println("Expected: " + Arrays.toString(expectedValues2));
        System.out.println("Actual: " + Arrays.toString(values2));
        System.out.println("Passed: " + test2Exercise2Pass + "\n");

        // 3. No values are divisible by k.

        // Initialize test values
        int k3 = 5;
        int[] values3 = {7, 3, 11, 1};
        int[] originalValues3 = values3.clone();
        int[] expectedValues3 = {1, 3, 7, 11};

        // Call method with test params and check if passed
        modifiedMergeSort(values3, k3);
        boolean test3Exercise2Pass = Arrays.equals(expectedValues3, values3);

        // Print output
        System.out.println("===== Test 3: No values are divisible by k =====");
        System.out.println("Input: k=" + k3 + ", values=" + Arrays.toString(originalValues3));
        System.out.println("Expected: " + Arrays.toString(expectedValues3));
        System.out.println("Actual: " + Arrays.toString(values3));
        System.out.println("Passed: " + test3Exercise2Pass + "\n");

        // 4. All values are divisible by k.

        // Initialize test values
        int k4 = 5;
        int[] values4 = {20, 5, 15, 10};
        int[] originalValues4 = values4.clone();
        int[] expectedValues4 = {5, 10, 15, 20};

        // Call method with test params and check if passed
        modifiedMergeSort(values4, k4);
        boolean test4Exercise2Pass = Arrays.equals(expectedValues4, values4);

        // Print output
        System.out.println("===== Test 4: All values are divisible by k =====");
        System.out.println("Input: k=" + k4 + ", values=" + Arrays.toString(originalValues4));
        System.out.println("Expected: " + Arrays.toString(expectedValues4));
        System.out.println("Actual: " + Arrays.toString(values4));
        System.out.println("Passed: " + test4Exercise2Pass + "\n");

        // 5. Duplicate values.

        // Initialize test values
        int k5 = 3;
        int[] values5 = {12, 5, 12, 7, 5, 6};
        int[] originalValues5 = values5.clone();
        int[] expectedValues5 = {6, 12, 12, 5, 5, 7};

        // Call method with test params and check if passed
        modifiedMergeSort(values5, k5);
        boolean test5Exercise2Pass = Arrays.equals(expectedValues5, values5);

        // Print output
        System.out.println("===== Test 5: Duplicate values =====");
        System.out.println("Input: k=" + k5 + ", values=" + Arrays.toString(originalValues5));
        System.out.println("Expected: " + Arrays.toString(expectedValues5));
        System.out.println("Actual: " + Arrays.toString(values5));
        System.out.println("Passed: " + test5Exercise2Pass + "\n");

        // 6. An already sorted array.

        // Initialize test values
        int k6 = 3;
        int[] values6 = {3, 6, 12, 4, 5, 8};
        int[] originalValues6 = values6.clone();
        int[] expectedValues6 = {3, 6, 12, 4, 5, 8};

        // Call method with test params and check if passed
        modifiedMergeSort(values6, k6);
        boolean test6Exercise2Pass = Arrays.equals(expectedValues6, values6);

        // Print output
        System.out.println("===== Test 6: An already sorted array =====");
        System.out.println("Input: k=" + k6 + ", values=" + Arrays.toString(originalValues6));
        System.out.println("Expected: " + Arrays.toString(expectedValues6));
        System.out.println("Actual: " + Arrays.toString(values6));
        System.out.println("Passed: " + test6Exercise2Pass + "\n");
    }
}
