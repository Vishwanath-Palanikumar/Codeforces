/*
 * Problem: 1862B - Sequence Game
 * Rating: 800
 * Link: https://codeforces.com/problemset/problem/1862/B
 *
 * Summary:
 * Given a sequence b obtained from an original sequence a
 * by selecting the first element and every subsequent element
 * that is greater than or equal to its immediate predecessor,
 * reconstruct any valid original sequence a.
 *
 * Input:
 * - Number of test cases (t).
 * - Length of the given sequence (n).
 * - n positive integers representing sequence b.
 *
 * Output:
 * - Print the length (m) of the reconstructed sequence.
 * - Print the m elements of the reconstructed sequence.
 * - The reconstructed sequence must satisfy n <= m <= 2 * n.
 *
 * Approach:
 * 1. Initialize an array of size 2 * n to store the
 *    reconstructed sequence.
 * 2. Insert the first element directly into the array.
 * 3. Traverse the remaining elements while maintaining
 *    the previous element (prev).
 * 4. If curr >= prev, insert curr once because it satisfies
 *    the selection condition.
 * 5. If curr < prev, insert curr twice:
 *    - The first occurrence is ignored because curr < prev.
 *    - The second occurrence is selected because it is
 *      equal to its immediate predecessor.
 * 6. Update prev to curr after each iteration.
 * 7. Maintain m as both the next insertion index and
 *    the length of the reconstructed sequence.
 * 8. Print m and use StringBuilder to efficiently output
 *    the reconstructed sequence.
 *
 * Key Observation:
 * Every decreasing adjacent pair in the given sequence
 * requires one additional element in the reconstructed sequence.
 * Duplicating the current element ensures that the original
 * selection rule produces the required sequence b.
 *
 * Maximum Output Length:
 * m = 1 + 2 * (n - 1) = 2 * n - 1
 * This satisfies the required constraint n <= m <= 2 * n.
 *
 * Time Complexity: O(n) per test case, since each element
 * is processed once and the reconstructed sequence is
 * traversed once for output.
 *
 * Space Complexity: O(n) auxiliary space for storing the
 * reconstructed sequence and the StringBuilder.
 */

package rating800;

import java.util.Scanner;

public class CF1862B_SequenceGame {
    public static void main(String[] args) {
        Scanner obj = new Scanner(System.in);

        int t = obj.nextInt();

        while(t-- > 0) {
            int n = obj.nextInt();
            int[] arr = new int[n * 2];
            int m = 0;

            int prev = obj.nextInt();
            arr[m++] = prev;

            for(int i = 1; i < n; i++) {
                int curr = obj.nextInt();

                if(curr < prev) {
                    arr[m++] = curr;
                }

                arr[m++] = curr;
                prev = curr;
            }

            System.out.println(m);

            for(int i = 0; i < m; i++) {
                System.out.print(arr[i] + " ");
            }
            System.out.println();
        }

        obj.close();
    }
}