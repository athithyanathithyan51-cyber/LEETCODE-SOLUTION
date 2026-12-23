class Solution {
    public int ladderLength(String beginWord, String endWord, List<String> wordList) {
        Set<String> s = new HashSet<>(wordList);

        if(!s.contains(endWord)) return 0;
        Queue<String> q = new LinkedList<>();
        q.offer(beginWord);

        int steps = 1;

        while(!q.isEmpty()){
            int size = q.size();
            for(int p=0;p<size;p++){
                String word = q.poll();
                
                if(word.equals(endWord))
                     return steps;//output

                char[] chars = word.toCharArray();
                for(int i=0;i<chars.length;i++){
                    char ori = chars[i];//h,o,t
                    for(char j = 'a' ;j<='z';j++){
                        chars[i] = j;
                        String next = new String(chars);

                        if(s.contains(next)){
                            q.offer(next);
                            s.remove(next);
                        }
                    }
                    chars[i] = ori;//zit -> hit
                }
            }
            steps++;
            
        }
        return 0;
    }
}