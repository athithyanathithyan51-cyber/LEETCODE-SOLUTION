class Solution {
    public int secondHighest(String s) {
        int count = 0;
        for(int i=9;i>=0;i--){
            if(s.contains(String.valueOf(i))){
                count++;
            }
            if(count == 2){
                return i;
            }
        }
        return -1;
    }
}