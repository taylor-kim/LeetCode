class Solution {
    public int nthUglyNumber(int n, int a, int b, int c) {
        return mySol3_by_hint_and_search_and_gpt(n, a, b, c);
    }

    public int mySol3_by_hint_and_search_and_gpt(int n, int a, int b, int c) {
        long lo = 1;
        long hi = 2 * (int)Math.pow(10, 9) + 1;

        long lcm = lcm(a, lcm(b, c));

        long abLcm = lcm(a, b);
        long bcLcm = lcm(b, c);
        long caLcm = lcm(c, a);

        while (lo < hi) {
            long mid = lo + (hi - lo) / 2;

            if (count2(mid, a, b, c, lcm, abLcm, bcLcm, caLcm) < (long)n) {
                lo = mid + 1;
            } else {
                hi = mid;
            }
        }

        return (int)lo;
    }

    private long count2(long n, long a, long b, long c, long lcm, long abLcm, long bcLcm, long caLcm) {
        long total = n / a + n / b + n / c;
        long aAndB = n / abLcm;
        long bAndC = n / bcLcm;
        long cAndA = n / caLcm;
        long aAndBAndC = n / lcm;

        return total - aAndB - bAndC - cAndA + aAndBAndC;
    }

    public int mySol_after_hint_fail(int n, int a, int b, int c) {
        int lo = 1;
        int hi = 2 * (int)Math.pow(10, 9) + 1;

        while (lo < hi) {
            int mid = lo + (hi - lo) / 2;

            if (count(mid, a, b, c) < n) {
                lo = mid + 1;
            } else {
                hi = mid;
            }
        }

        return lo;
    }

    private int count(int n, int a, int b, int c) {
        System.out.println("start");
        int num = 0;
        while (n > 0) {
            num++;
            if (num % a == 0 || num % b == 0 || num % c == 0) {
                n--;
            }

            System.out.println("num:%d, n:%d".formatted(num, n));
        }

        System.out.println("end");

        return num;
    }

    public int mySol_fail_by_hint(int n, int a, int b, int c) {
        long lcm = lcm(c, lcm(a, b));

        int max = 2 * (int)Math.pow(10, 9);

        for (int i = 1; i <= lcm; i++) {
            if (i % a == 0 || i % b == 0 || i % c == 0) {
                n--;
            }

            if (n == 0) return i;
        }

        return -1;
    }

    private long gcd(long a, long b) {
        if (b == 0) return a;

        return gcd(b, a % b);
    }

    private long lcm(long a, long b) {
        return a * b / gcd(a, b);
    }
}