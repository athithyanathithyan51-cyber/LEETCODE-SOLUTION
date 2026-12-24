class Solution {
    public int minDeletion(String s, int k) {
        int freq[] = new int[26];

        for(char ch:s.toCharArray()){
            freq[ch - 'a']++;
        }
        List<Integer> ls = new ArrayList<>();
        for(int i:freq){
            if(i>0){
                ls.add(i);
            }
        }
        if(ls.size()<=k) return 0;

        Collections.sort(ls);
        int count = 0;
        while(ls.size()>k){
            count += ls.remove(0);
        }
        return count;
    }
}