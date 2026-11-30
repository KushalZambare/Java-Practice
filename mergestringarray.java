class MergeStringArray {
    public static void main(String[] args) {
        int[] nums = {34, 7, 11, 11};
        int n = nums.length;

        String[] str = new String[n / 2];
        int k = 0;

        for (int i = 0; i < n; i += 2) {
            str[k] = "" + nums[i] + nums[i + 1];
            k++;
        }

        String smallest = str[0];
        for (int i = 1; i < str.length; i++) {
            if (Integer.parseInt(str[i]) < Integer.parseInt(smallest)) {
                smallest = str[i];
            }
        }

        System.out.println(Integer.parseInt(smallest));
    }
}