class Solution {
    public int balancedStringSplit(String s) {
        int count = 0;
        int steps = 0;
        char[] chars = s.toCharArray();
        for(char ch : chars){
            if(ch == 'R'){
                count++;
            }
            else{
                count--;
            }
            if(count == 0){
                steps++;
            }
        }
        return steps;
    }
}