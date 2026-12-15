class Solution {
    public int findCircleNum(int[][] isConnected) {
        int n = isConnected.length;
        int count = 0;
        int vis[] = new int[n];
        for(int i=0;i<n;i++){
            if(vis[i]!=1){
                count++;
                dfs(i,vis,isConnected);
            }
        }
        return count;
    }
    private void dfs(int Node,int[] vis,int[][] isConnected){
        vis[Node] = 1;
        
        int n = isConnected.length;
        for(int i=0;i<n;i++){
            if(isConnected[Node][i] == 1 && vis[i]!=1){
                dfs(i,vis,isConnected);
            }
        }
    }
}