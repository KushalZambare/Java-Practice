import java.util.HashSet;
public class intersection {
    public int[] intersect(int[] nums1, int[] nums2) {
        HashSet<Integer> set = new HashSet<>();
        HashSet<Integer> result = new HashSet<>();

        for (int i = 0; i < nums1.length; i++) {
            set.add(nums1[i]);
        }

        for (int i = 0; i < nums2.length; i++) {
            if (set.contains(nums2[i])) {
                result.add(nums2[i]);
            }
        }

        int[] ans = new int[result.size()];

        int i = 0;
        for (int num : result) {
            ans[i] = num;
            i++;
        }

        return ans;
    }
    public static void main(String[] args) {
        intersection intersection = new intersection();
        int[] nums1 = {1, 2, 2, 1};
        int[] nums2 = {2, 2};
        int[] result = intersection.intersect(nums1, nums2); 
        for (int num : result) {
            System.out.print(num + " ");
        }
    }
}