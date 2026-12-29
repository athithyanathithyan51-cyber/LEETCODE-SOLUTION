class Solution {
    public int numJewelsInStones(String jewels, String stones) {
        HashSet<Character> hs = new HashSet<>();
        int count = 0;

        for(char ch : jewels.toCharArray()){
            hs.add(ch);
        }
        for(char c : stones.toCharArray()){
            if(hs.contains(c)){
                count++;
            }
        }
        return count;
    }
}