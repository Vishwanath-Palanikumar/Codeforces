/*
 * Problem: 1877A - Goals of Victory
 * Rating: 800
 * Link: https://codeforces.com/problemset/problem/1877/A
 *
 * Summary:
 * Given the efficiencies of n - 1 teams in a football
 * tournament, determine the efficiency of the missing team.
 * A team's efficiency is defined as the total goals scored
 * minus the total goals conceded.
 *
 * Input:
 * - Number of test cases (t).
 * - Number of teams (n) for each test case.
 * - n - 1 integers representing the known team efficiencies.
 *
 * Output:
 * - Print the efficiency of the missing team.
 *
 * Key Observation:
 * Every goal scored by one team is a goal conceded by
 * another team. Therefore, the sum of the efficiencies
 * of all teams in the tournament must always be zero.
 *
 * Approach:
 * 1. Read the number of teams (n).
 * 2. Initialize sum to zero.
 * 3. Read the efficiencies of the n - 1 known teams
 *    and accumulate their values in sum.
 * 4. Negate the sum to obtain the missing team's efficiency.
 * 5. Print the result.
 *
 * Formula:
 * Sum of all team efficiencies = 0
 * Missing team's efficiency = -sum
 *
 * Time Complexity: O(n) per test case, since all n - 1
 * known efficiencies are processed exactly once.
 *
 * Space Complexity: O(1) auxiliary space, since only
 * a fixed number of variables are used.
 */

package rating800;

import java.util.Scanner;

public class CF1877A_GoalsOfVictory {
    public static void main(String[] args) {
        Scanner obj = new Scanner(System.in);

        int t = obj.nextInt();

        while(t-- > 0) {
            int n = obj.nextInt();
            int sum = 0;

            for(int i = 0; i < n - 1; i++) {
                sum += obj.nextInt();
            }

            System.out.println(-sum);
        }

        obj.close();
    }
}
