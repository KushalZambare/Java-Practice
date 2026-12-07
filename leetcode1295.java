public class leetcode1295 {
    public int findNumbers(int[] nums) {
        int count = 0;
        int  even = 0;
        for(int i = 0; i < nums.length; i++){
            if(nums[i] ==0){
                count = 1;
            }
            else{
                while(nums[i] != 0){
                    nums[i] = nums[i]/10;
                    count++;
                }
                if(count % 2 == 0){
                    even++;
                }
            }
            count = 0;
        }
        return even;
 
    }
    public static void main(String[] args) {
        leetcode1295 obj = new leetcode1295();
        int[] nums = {437,315,322,431,686,264,442};
        System.out.println(obj.findNumbers(nums));
    }
}