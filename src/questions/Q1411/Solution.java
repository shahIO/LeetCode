package questions.Q1411;

public class Solution {
    private static final long MOD = 1_000_000_007L;
    public int numOfWays(int n) {

        long A = 6, B = 6;
        for (int k = 2; k <= n; k++) {
            long newA = (3 * A + 2 * B) % MOD;
            long newB = (2 * A + 2 * B) % MOD;
            A = newA; B = newB;
        }
        return (int)((A + B) % MOD);
    }
}
