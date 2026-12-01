/*
 * Problem: 1971A - My First Sorting Problem
 * Rating: 800
 * Link: https://codeforces.com/problemset/problem/1971/A
 *
 * Summary:
 * Given two integers x and y, print them in non-decreasing
 * order, with the smaller integer followed by the larger one.
 *
 * Input:
 * - Number of test cases (t).
 * - Two space-separated integers x and y for each test case.
 *
 * Output:
 * - Print the minimum of x and y, followed by the maximum
 *   of x and y, separated by a space.
 *
 * Approach:
 * 1. Read the two integers x and y.
 * 2. Use Math.min(x, y) to determine the smaller integer.
 * 3. Use Math.max(x, y) to determine the larger integer.
 * 4. Print the minimum followed by the maximum using printf().
 * 5. If both integers are equal, print the same value twice.
 *
 * Key Observation:
 * Sorting two integers does not require a sorting algorithm.
 * Their correct order can be determined directly using
 * the minimum and maximum functions.
 *
 * Time Complexity: O(1) per test case.
 * Space Complexity: O(1) auxiliary space.
 */

package rating800;

import java.util.Scanner;

public class CF1971A_MyFirstSortingProblem {
    public static void main(String[] args) {
        Scanner obj = new Scanner(System.in);

        int t = obj.nextInt();

        while(t-- > 0) {
            int x = obj.nextInt();
            int y = obj.nextInt();

            System.out.printf("%d %d\n", Math.min(x, y), Math.max(x, y));
        }

        obj.close();
    }
}
