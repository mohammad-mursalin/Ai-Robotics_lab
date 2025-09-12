public class TravelingSalesman {
    static int N = 4; // number of cities
    static int[][] dist = {
            {0, 10, 15, 20},
            {10, 0, 35, 25},
            {15, 35, 0, 30},
            {20, 25, 30, 0}
    };

    static int tsp(int mask, int pos, int[][] dp) {
        // all cities visited
        if (mask == (1 << N) - 1) {
            return dist[pos][0]; // return to starting city
        }

        if (dp[mask][pos] != -1) return dp[mask][pos];

        int ans = Integer.MAX_VALUE;
        for (int city = 0; city < N; city++) {
            if ((mask & (1 << city)) == 0) {
                int newAns = dist[pos][city] + tsp(mask | (1 << city), city, dp);
                ans = Math.min(ans, newAns);
            }
        }
        return dp[mask][pos] = ans;
    }

    public static void main(String[] args) {
        int[][] dp = new int[1 << N][N];
        for (int i = 0; i < (1 << N); i++) {
            for (int j = 0; j < N; j++) {
                dp[i][j] = -1;
            }
        }

        int minCost = tsp(1, 0, dp); // start from city 0
        System.out.println("Minimum traveling cost: " + minCost);
    }
}
