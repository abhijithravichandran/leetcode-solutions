class Solution {
    public int[] twoSum(int[] nums, int target) {
        int n = nums.length; 

        HashMap<Integer,Integer> hash = new HashMap<>();

        for(int i = 0; i < n; i++){
            int cur = nums[i];
            int need = target-cur; 
            if(hash.containsKey(need)){
                return new int[]{hash.get(need),i};
            }
            hash.put(cur,i);
        }

        return new int[]{-1,-1};
    }
}