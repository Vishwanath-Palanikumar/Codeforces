/*
 * Problem: 1472B - Fair Division
 * Rating: 800
 * Link: https://codeforces.com/problemset/problem/1472/B
 *
 * Summary:
 * Given n candies, each weighing either 1 gram or 2 grams,
 * determine whether Alice and Bob can divide all the candies
 * such that both receive an equal total weight.
 * Candies cannot be cut into smaller pieces.
 *
 * Input:
 * - Number of test cases (t).
 * - Number of candies (n) for each test case.
 * - n integers representing the weights of the candies.
 *
 * Output:
 * - Print "YES" if a fair division is possible.
 * - Otherwise, print "NO".
 *
 * Approach:
 * 1. Count the number of 1-gram and 2-gram candies
 *    while calculating the total weight.
 * 2. If the total weight is odd, a fair division
 *    is impossible.
 * 3. If there are no 1-gram candies and the number
 *    of 2-gram candies is odd, a fair division is
 *    impossible.
 * 4. Otherwise, a fair division is always possible.
 *
 * Time Complexity: O(n) per test case, since all
 * candies are processed exactly once.
 *
 * Space Complexity: O(1) auxiliary space.
 */

package rating800;

import java.util.Scanner;

public class CF1472B_FairDivision {
    public static void main(String[] args) {
        Scanner obj = new Scanner(System.in);

        int t = obj.nextInt();

        while(t-- > 0) {
            int n = obj.nextInt();
            int ones = 0, twos = 0, sum = 0;

            for(int i = 0; i < n; i++) {
                int num = obj.nextInt();
                sum += num;
                if(num == 1)
                    ones++;
                else
                    twos++;
            }

            if(sum % 2 != 0)
                System.out.println("NO");
            else if(ones == 0 && twos % 2 != 0)
                System.out.println("NO");
            else
                System.out.println("YES");
        }

        obj.close();
    }
}
