package leet.arrays;

import java.util.Arrays;

/**
 * @author Srikanth L Peresandra
 **/
public class RotateArrays {

    static class Solution {
        public void rotate(int[] nums, int k) {

            for(int numRotations=0;numRotations<k;numRotations++) {
                int temp=nums[nums.length-1];
                int previous=nums[0],current;
                for(int i=1;i<nums.length;i++) {
                    current=nums[i];
                    nums[i] = previous;
                    previous = current;
                }
                nums[0] = previous;
            }
        }
}
    public static void main(String[] args) {
        Solution solution = new Solution();
        int [] nums = new int[]{1,2,3,4,5,6,7,8,9,10};
        solution.rotate(nums,10);
        System.out.println(Arrays.toString(nums));
    }
}
