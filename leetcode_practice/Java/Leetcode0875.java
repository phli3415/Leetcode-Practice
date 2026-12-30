class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        int left = 1, right = 0;
        for (int p : piles) right = Math.max(right, p);

        while (left < right) {
            int mid = left + (right - left) / 2;
            if (hours(mid, piles) <= h) right = mid;   // 吃得完：mid 可能是答案
            else left = mid + 1;                       // 吃不完：速度太慢
        }
        return left;
    }

    public long hours(int k, int[] piles) {
        long t = 0;
        for (int p : piles) t += (p + (long) k - 1) / k;   // 向上取整
        return t;
    }
}