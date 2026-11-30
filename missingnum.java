import java.util.Arrays;
public class missingnum {
    public static void main(String[] args) {
        int[] arr = {2,1};
        int n = arr.length;
        Arrays.sort(arr);
        int num = n;
        for (int i = 0; i < n; i++) {
            if (arr[i] != i ) {
                num = i;
                break;
            }
        }
        System.out.println(num);
    }
}