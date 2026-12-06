/*
 * Problem: 1859A - United We Stand
 * Rating: 800
 * Link: https://codeforces.com/problemset/problem/1859/A
 *
 * Summary:
 * Given an array of positive integers, partition its elements
 * into two non-empty arrays b and c such that no element
 * of array c is a divisor of any element of array b.
 *
 * Input:
 * - Number of test cases (t).
 * - Number of elements (n) for each test case.
 * - n positive integers representing the original array.
 *
 * Output:
 * - Print -1 if a valid partition is impossible.
 * - Otherwise, print the lengths of arrays b and c,
 *   followed by their respective elements on separate lines.
 *
 * Key Observation:
 * A larger positive integer cannot divide a smaller positive
 * integer. Therefore, placing all maximum elements into
 * array c and all remaining elements into array b guarantees
 * that the divisibility condition is satisfied.
 *
 * Approach:
 * 1. Read and store all n elements in an array.
 * 2. Find the maximum element while reading the input.
 * 3. Traverse the array to count occurrences of the maximum.
 * 4. If count == n, all elements are identical, making a
 *    valid partition impossible. Print -1.
 * 5. Otherwise, calculate the lengths of the two arrays:
 *    - Array b: n - count
 *    - Array c: count
 * 6. Traverse the original array and print all elements
 *    smaller than the maximum as array b.
 * 7. Print the maximum element count times as array c.
 *
 * Time Complexity: O(n) per test case, since all traversals
 * are linear and no sorting or nested loops are required.
 *
 * Space Complexity: O(n) auxiliary space for storing the
 * original array.
 */

package rating800;

import java.util.Scanner;

public class CF1859A_UnitedWeStand {
    public static void main(String[] args) {
        Scanner obj = new Scanner(System.in);

        int t = obj.nextInt();

        while(t-- > 0) {
            int n = obj.nextInt();
            int[] arr = new int[n];

            int max = Integer.MIN_VALUE, count = 0;
            for(int i = 0; i < n; i++) {
                arr[i] = obj.nextInt();

                if(arr[i] > max) {
                    max = arr[i];
                    count = 1;
                } else if(arr[i] == max) {
                    count++;
                }
            }

            if(count == n) {
                System.out.println(-1);
                continue;
            }

            System.out.println((n - count) + " " + count);
            for(int i = 0; i < n; i++) {
                if(arr[i] != max)
                    System.out.print(arr[i] + " ");
            }
            System.out.println();
            for(int i = 0; i < count; i++) {
                System.out.print(max + " ");
            }
            System.out.println();
        }

        obj.close();
    }
}
