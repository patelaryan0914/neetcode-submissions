class Solution {
    public boolean hasDuplicate(int[] nums) {
        HashMap<Integer,Integer> hashmap=new HashMap<Integer,Integer>();
        for(int i=0;i<nums.length;i++){
            int cnt=hashmap.get(nums[i])== null ?0:hashmap.get(nums[i]);
            hashmap.put(nums[i],cnt+1);
        }
        for(int i=0;i<nums.length;i++){
            if(hashmap.get(nums[i]) >1){
                return true;
            }
        }
        return false;
    }
}