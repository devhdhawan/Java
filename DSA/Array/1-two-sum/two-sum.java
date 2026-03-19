class Solution {
    public int[] twoSum(int[] nums, int target) {
        // Create HashMap
        Map<Integer,Integer> mp = new HashMap<Integer,Integer>();
        int[] ans =  new int[2];

        for (int i=0;i<nums.length;i++){
            if(mp.containsKey(target-nums[i])){
                ans[0] = mp.get(target-nums[i]);
                ans[1] = i;
            }else{
                mp.put(nums[i],i);
            }
        }

        return ans;
    }
}