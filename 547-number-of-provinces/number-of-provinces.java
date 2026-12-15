class Solution {
    public int findCircleNum(int[][] isConnected) {
        int n = isConnected.length;
        int count = 0;
        int vis[] = new int[n];
        for(int i=0;i<n;i++){
            if(vis[i]!=1){
                count++;
                bfs(i,vis,isConnected);
            }
        }
        return count;
    }
    private void bfs(int Node,int[] vis,int[][] isConnected){
        
        Queue<Integer> q = new LinkedList<>();
        q.add(Node);
        vis[Node] = 1;
        int n = isConnected.length;
        while(!q.isEmpty()){
            int temp = q.poll();
            vis[temp] = 1;
             for(int i=0;i<n;i++){
                if(isConnected[temp][i] == 1 && vis[i]!= 1){
                    q.add(i);
                }
             }  
        }
        }
    }