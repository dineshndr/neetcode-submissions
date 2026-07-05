
class Solution {
    public boolean hasDuplicate(int[] nums) {
    Map<Integer, Integer> hash_map= new HashMap<>();
     for(int i= 0;i<nums.length;i++)
        {
            if (hash_map.containsKey(nums[i])) return true;
            else hash_map.put(nums[i], hash_map.getOrDefault(nums[i],0)+1);        }
        return false;
    }
}