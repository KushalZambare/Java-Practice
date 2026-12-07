public class leetcode1732 {
    public int largestAltitude(int[] gain) {
        int n = gain.length;
        int[] altitudes = new int[n + 1];
        altitudes[0] = 0;
        for (int i = 0; i < n; i++) {
            altitudes[i + 1] = altitudes[i] + gain[i];
        }
        int maxAltitude = altitudes[0];
        for (int i = 1; i <= n; i++) {
            maxAltitude = Math.max(maxAltitude, altitudes[i]);
        }
        return maxAltitude;
    }
    public static void main(String[] args) {
        leetcode1732 solution = new leetcode1732();
        int[] gain = {-5, 1, 5, 0, -7};
        int result = solution.largestAltitude(gain);
        System.out.println("The largest altitude is: " + result);
    }
}
