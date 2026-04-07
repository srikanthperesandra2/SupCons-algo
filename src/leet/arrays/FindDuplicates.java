package leet.arrays;

import java.util.HashMap;

/**
 * @author Srikanth L Peresandra
 **/
public class FindDuplicates {

    static class Solution {
        public boolean containsDuplicate(int[] nums) {
            HashMap<String,Integer> map = new HashMap<>();

            for(int i=0;i<nums.length;i++) {
                if(map.containsKey(nums[i]+"")) {
                    map.put(nums[i]+"",1);
                    return true;
                }
                map.put(nums[i]+"",0);
            }
            return false;
        }

}

    public static void main(String[] args) {
        Solution solution = new Solution();
        solution.containsDuplicate(new int []{1,2,1,1,4,3});
    }
}
