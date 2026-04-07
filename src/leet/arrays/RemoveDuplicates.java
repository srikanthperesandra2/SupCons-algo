package leet.arrays;

/**
 * @author Srikanth L Peresandra
 **/

import java.util.*;

/**
 * @author Srikanth L Peresandra
 **/
public class RemoveDuplicates {
    static class Solution {
    public int removeDuplicates(int[] nums) {
        List<Integer> result = new ArrayList<>();
        int previousElement = nums[0];
        result.add(previousElement);
        for(int i=1;i<nums.length;i++) {
            if(previousElement!=nums[i]) {
                result.add(nums[i]);
                previousElement=nums[i];
            }
        }

        for(int i=0;i<result.size();i++) {
            nums[i] = result.get(i);
        }
        return result.size();
    }
        public int removeDuplicatesEffecient(int[] nums) {
        int previousElement = nums[0];
        int previousIndex = 0;
        int distinct = 1;
        for(int i=1;i<nums.length;i++) {
            if(previousElement!=nums[i]) {
                previousElement=nums[i];
                nums[++previousIndex] =nums[i];
                ++distinct;
            }
        }
        return distinct;
    }
}
    public static void main(String[] args) {
        int nums [] = new int [] {1,2,3,3,4,5,5,5};
        Solution solution = new Solution();
        int size = solution.removeDuplicates(nums);
        for(int i=0;i<size;i++) {
            System.out.println(nums[i]);
        }
        List<Integer> ints = null;
        for(Integer inte:ints) {
            System.out.println(inte);
        }
    }

}
