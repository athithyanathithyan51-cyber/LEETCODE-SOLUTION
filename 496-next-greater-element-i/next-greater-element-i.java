class Solution {
    public int[] nextGreaterElement(int[] nums1, int[] nums2) {
        int[] res = new int[10001];
        Stack<Integer> s = new Stack<>();
        int n = nums2.length;
        Arrays.fill(res,-1);
        for(int i=n-1;i>=0;i--){
            while(!s.isEmpty() && nums2[i]>=s.peek()){
                s.pop();
            }
            if(!s.isEmpty()){
                res[nums2[i]] = s.peek();
            }
            s.push(nums2[i]);
        }
        
        for(int i=0;i<nums1.length;i++){
            nums1[i] = res[nums1[i]];
        }
        return nums1;

    }
}