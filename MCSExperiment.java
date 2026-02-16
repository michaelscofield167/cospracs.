import java.util.Random;

public class MCSExperiment {

    static long counterOn3 = 0;
    static long counterOn2A = 0;
    static long counterOn2B = 0;
    static long counterOn = 0;

    // O(n^3)
    public static int mcsOn3(int[] X) {
        counterOn3 = 0;
        int n = X.length;
        int maxsofar = 0;

        for (int low = 0; low < n; low++) {
            for (int high = low; high < n; high++) {
                int sum = 0;
                for (int r = low; r < high; r++) {
                    sum += X[r];
                    counterOn3++;   // core operation
                }
                if (sum > maxsofar) {
                    maxsofar = sum;
                }
            }
        }
        return maxsofar;
    }

    // O(n^2) version A
    public static int mcsOn2A(int[] X) {
        counterOn2A = 0;
        int n = X.length;
        int maxsofar = 0;

        for (int low = 0; low < n; low++) {
            int sum = 0;
            for (int r = low; r < n; r++) {
                sum += X[r];
                counterOn2A++;  // core operation
                if (sum > maxsofar) {
                    maxsofar = sum;
                }
            }
        }
        return maxsofar;
    }

    // O(n^2) version B (prefix sums)
    public static int mcsOn2B(int[] X) {
        counterOn2B = 0;
        int n = X.length;

        int[] sumTo = new int[n + 1];
        sumTo[0] = 0;

        for (int i = 1; i <= n; i++) {
            sumTo[i] = sumTo[i - 1] + X[i - 1];
        }

        int maxsofar = 0;

        for (int low = 0; low < n; low++) {
            for (int high = low + 1; high <= n; high++) {
                int sum = sumTo[high] - sumTo[low];
                counterOn2B++;  // core operation
                if (sum > maxsofar) {
                    maxsofar = sum;
                }
            }
        }
        return maxsofar;
    }

    // O(n) Kadane
    public static int mcsOn(int[] X) {
        counterOn = 0;
        int N = X.length;
        int maxSoFar = 0;
        int maxToHere = 0;

        for (int i = 0; i < N; i++) {
            maxToHere = Math.max(maxToHere + X[i], 0);
            maxSoFar = Math.max(maxSoFar, maxToHere);
            counterOn++;   // core operation
        }

        return maxSoFar;
    }

    // Generate random array with about 1/3 negatives
    public static int[] generateArray(int n) {
        Random rand = new Random();
        int[] X = new int[n];

        for (int i = 0; i < n; i++) {
            int value = rand.nextInt(n) + 1;
            if (rand.nextInt(3) == 0) {
                value = -value;
            }
            X[i] = value;
        }

        return X;
    }

    public static void main(String[] args) {

        int[] testSizes = {100, 1000, 10000, 100000, 1000000};

        System.out.printf("%-10s %-15s %-15s %-15s %-15s\n",
                "n", "O(n^3)", "O(n^2)A", "O(n^2)B", "O(n)");

        for (int n : testSizes) {

            int[] X = generateArray(n);

            // Be careful: O(n^3) only safe for small n
            if (n <= 1000) {
                mcsOn3(X);
            } else {
                counterOn3 = -1; // skip
            }

            if (n <= 10000) {
                mcsOn2A(X);
                mcsOn2B(X);
            } else {
                counterOn2A = -1;
                counterOn2B = -1;
            }

            mcsOn(X);

            System.out.printf("%-10d %-15d %-15d %-15d %-15d\n",
                    n, counterOn3, counterOn2A, counterOn2B, counterOn);
        }
    }
}
