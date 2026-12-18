class Solution {
    public int[] twoSum(int[] nums, int target) {
        HashMap<Integer,Integer> hashmap = new HashMap<>();
        for (int i=0;i<nums.length;i++){
            hashmap.put(nums[i],i);
        }
        int[] ans = new int[2];
        for (int i=0;i<nums.length;i++){
            if(hashmap.get(target-nums[i]) == null){
                continue;
            }
            if(hashmap.get(target-nums[i]) != i ? true:false)
            { 
                if(hashmap.get(target-nums[i])>i){

                ans[0]=i;
                ans[1]=hashmap.get(target-nums[i]);
                }else{
                    ans[1]=i;
                ans[0]=hashmap.get(target-nums[i]);
                }
            }
        }
        return ans;
    }
}
