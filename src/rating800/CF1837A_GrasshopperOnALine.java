/*
 * Problem: 1837A - Grasshopper on a Line
 * Rating: 800
 * Link: https://codeforces.com/problemset/problem/1837/A
 *
 * Summary:
 * A grasshopper starts at position 0 and must reach position x
 * using the minimum number of jumps. Each jump distance must
 * not be divisible by k.
 *
 * Input:
 * - Number of test cases (t).
 * - Two integers x and k for each test case, representing
 *   the destination and the jump constraint, respectively.
 *
 * Output:
 * - Print the minimum number of jumps required.
 * - Print the individual jump distances whose sum equals x
 *   and none of which are divisible by k.
 *
 * Approach:
 * 1. Read the destination x and the constraint k.
 * 2. If x is not divisible by k, the grasshopper can reach
 *    the destination directly using a single jump of length x.
 * 3. Otherwise, divide the distance into two jumps:
 *    - First jump of length 1.
 *    - Second jump of length x - 1.
 * 4. Since k >= 2, the first jump is always valid.
 * 5. Since x is divisible by k, x - 1 is not divisible
 *    by k, making the second jump valid as well.
 * 6. Print the minimum number of jumps and their distances.
 *
 * Key Observation:
 * The destination can always be reached using at most two
 * jumps. If a single jump is invalid, splitting the distance
 * into 1 and x - 1 guarantees two valid jumps.
 *
 * Time Complexity: O(1) per test case, since only constant
 * arithmetic operations and comparisons are required.
 *
 * Space Complexity: O(1) auxiliary space.
 */

package rating800;

import java.util.Scanner;

public class CF1837A_GrasshopperOnALine {
    public static void main(String[] args) {
        Scanner obj = new Scanner(System.in);

        int t = obj.nextInt();

        while(t-- > 0) {
            int x = obj.nextInt();
            int k = obj.nextInt();

            int n = (x % k != 0) ? 1 : 2;
            System.out.println(n);
            System.out.println((n == 1) ? x : 1 + " " + (x - 1));
        }

        obj.close();
    }
}