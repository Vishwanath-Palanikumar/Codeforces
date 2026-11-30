/*
 * Problem: 1283A - Minutes Before the New Year
 * Rating: 800
 * Link: https://codeforces.com/problemset/problem/1283/A
 *
 * Summary:
 * Given the current time in 24-hour format, determine
 * the number of minutes remaining until the New Year,
 * which begins at midnight.
 *
 * Input:
 * - Number of test cases (t).
 * - Two integers h and m representing the current
 *   hour and minute for each test case.
 *
 * Output:
 * - Print the number of minutes remaining until midnight.
 *
 * Approach:
 * 1. Read the current hour (h) and minute (m).
 * 2. Initialize the remaining minutes to zero.
 * 3. Increment the hour until it reaches 23, adding
 *    60 minutes during each iteration.
 * 4. Add (60 - m) to account for the remaining minutes.
 * 5. Print the total number of minutes remaining.
 *
 * Mathematical Equivalent:
 * Answer = (23 - h) * 60 + (60 - m)
 *        = 1440 - (h * 60 + m)
 *
 * Time Complexity: O(1) per test case, since the loop
 * executes at most 23 times.
 *
 * Space Complexity: O(1) auxiliary space.
 */

package rating800;

import java.util.Scanner;

public class CF1283A_MinutesBeforeTheNewYear {
    public static void main(String[] args) {
        Scanner obj = new Scanner(System.in);

        int t = obj.nextInt();

        while(t-- > 0) {
            int h = obj.nextInt();
            int m = obj.nextInt();

            System.out.println(1440 - (h * 60 + m));
        }

        obj.close();
    }
}
