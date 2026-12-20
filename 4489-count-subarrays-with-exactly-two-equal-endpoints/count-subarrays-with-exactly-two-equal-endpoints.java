class Solution {
    public int countSubarrays(int[] nums) {
        HashSet<Integer> hs = new HashSet<>();
        for(int i:nums){
            hs.add(i);
        }
        return nums.length - hs.size();
    }
}